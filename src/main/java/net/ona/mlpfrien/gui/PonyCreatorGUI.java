package net.ona.mlpfrien.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.PacketDistributor;
import net.ona.mlpfrien.data.AppearanceData;
import net.ona.mlpfrien.data.PonyAttachments;
import net.ona.mlpfrien.data.PonyData;
import net.ona.mlpfrien.network.AppearanceDataPayload;
import net.ona.mlpfrien.network.PonyDataPayload;
import net.ona.mlpfrien.ponyvisuals.player.PlayerPonyModel;
import net.ona.mlpfrien.ponyvisuals.generic.CutieMarkManager;
import net.ona.mlpfrien.ponyvisuals.player.render.PlayerPonyTextureManager;
import net.ona.mlpfrien.util.BasicUtilities;
import net.ona.mlpfrien.util.PonySlider;
import net.ona.mlpfrien.util.TextImageButton;

import java.util.ArrayList;
import java.util.List;

import static net.ona.mlpfrien.util.BasicUtilities.id;

public class PonyCreatorGUI extends Screen {
    public PonyCreatorGUI(boolean superficial) {
        super(Component.literal("Pony Creation"));
        this.notSuperficial = superficial;
    }
    private enum PAGES {
        RACE,
        CREATOR,
        MARK
    }
    private enum TABS {
        body,
        mane,
        eye,
        other
    }
    private PonyData ponyData;
    private AppearanceData appearanceData;
    private Player player;
    private PonyData.RACES selectedRace;
    private ColorPickerWidget coatPicker;
    private ColorPickerWidget manePicker;
    private ColorPickerWidget eyePicker;
    private ColorPickerWidget magicPicker;
    private List<ColorPickerWidget> pickers = new ArrayList<>();
    private PAGES thisPage;
    private TextImageButton maneStyleButton;
    private TextImageButton snoutButton;
    private TextImageButton eyesButton;
    private TextImageButton lastConfirm;
    private PonySlider heightSlider;
    private PonySlider wingSizeSlider;
    private final boolean notSuperficial;
    public static Screen resumeScreen;

    @Override
    protected void init() {
        super.init();
        LocalPlayer playerInit = Minecraft.getInstance().player;
        assert playerInit != null;
        player = playerInit;
        ponyData = player.getData(PonyAttachments.PONY_DATA);
        appearanceData = player.getData(PonyAttachments.APPEARANCE_DATA);
        selectedRace = ponyData.race();

        choosePage(thisPage != null ? thisPage : (notSuperficial ? PAGES.CREATOR : PAGES.RACE));
    }
    private static final WidgetSprites LETTER_SPRITES = new WidgetSprites(id("textbox_letter_gui"),id("textbox_letter_gui03"),id("textbox_letter_gui02"),
            id("textbox_letter_gui03"));
    private static final WidgetSprites OPTION_SPRITES = new WidgetSprites(id("textbox_gui"),id("textbox_gui03"),id("textbox_gui02"),
            id("textbox_gui03"));
    private static final WidgetSprites CONFIRM_SPRITES = new WidgetSprites(id("textbox_confirm_gui"),id("textbox_confirm_gui03"),id("textbox_confirm_gui02"),
            id("textbox_confirm_gui03"));
    private static final ResourceLocation ColorBoxSprite = id("textures/gui/colorbox_gui.png");
    private static final ResourceLocation DescriptionSprite = id("textures/gui/description_gui.png");

    private void choosePage(PAGES curPage) {
        switch (curPage) {
            case RACE -> buildPageOne();
            case CREATOR -> buildPageTwo();
            case MARK -> buildPageThree();
        }
        thisPage=curPage;
    }
    public static Screen takeResumeScreen() {
        Screen screen = resumeScreen;
        resumeScreen = null;
        return screen;
    }

    public static void clearResumeScreen() {
        resumeScreen = null;
    }

    @Override
    public void onClose() {
        if (notSuperficial) {
            super.onClose();
        } else {
            resumeScreen = this;
            Minecraft.getInstance().setScreen(new PauseScreen(true));
        }
    }

    private void buildPageOne() {
        clearWidgets();

        this.addRenderableWidget(new TextImageButton(this.width / 2 +145, this.height / 2 + 100, 56, 29, CONFIRM_SPRITES, button -> {
            choosePage(PAGES.CREATOR);}, Component.literal("Confirm"), this.font));
        this.addRenderableWidget(new TextImageButton(this.width / 2 -175, this.height / 2 - 10, 86, 29, OPTION_SPRITES, button ->{
            selectedRace= PonyData.RACES.PEGASUS;
            updateTextureP(player, withRace(selectedRace,ponyData));}, Component.literal("Pegasus"), this.font));
        this.addRenderableWidget(new TextImageButton(this.width / 2 -175, this.height / 2 + 25, 86, 29, OPTION_SPRITES, button ->{
            selectedRace= PonyData.RACES.UNICORN;
            updateTextureP(player, withRace(selectedRace,ponyData));}, Component.literal("Unicorn"), this.font));
        this.addRenderableWidget(new TextImageButton(this.width / 2 -175, this.height / 2 - 45, 86, 29, OPTION_SPRITES, button ->{
            selectedRace= PonyData.RACES.EARTH;
            updateTextureP(player, withRace(selectedRace,ponyData));}, Component.literal("Earth Pony"), this.font));
    }

    private void buildPageTwo() {
        clearWidgets();
        this.addRenderableWidget(new TextImageButton(this.width / 2 -160, this.height / 2 - 80, 86, 29, OPTION_SPRITES, button ->{
            updateTab(TABS.body);}, Component.literal("Body"), this.font));
        this.addRenderableWidget(new TextImageButton(this.width / 2 -160, this.height / 2 - 40, 86, 29, OPTION_SPRITES, button ->{
            updateTab(TABS.mane);}, Component.literal("Mane"), this.font));
        this.addRenderableWidget(new TextImageButton(this.width / 2 -160, this.height / 2 , 86, 29, OPTION_SPRITES, button ->{
            updateTab(TABS.eye);}, Component.literal("Face"), this.font));
        this.addRenderableWidget(new TextImageButton(this.width / 2 -160, this.height / 2 + 40, 86, 29, OPTION_SPRITES, button ->{
            updateTab(TABS.other);}, Component.literal("Other"), this.font));
        maneStyleButton = new TextImageButton(this.width / 2 +60, this.height / 2 +100, 86, 29, OPTION_SPRITES, button ->{
            updateTextureA(player, withManeStyle(BasicUtilities
                    .loopingInt(PlayerPonyModel.maneStyles-1,appearanceData.maneStyle()),appearanceData));}, Component.literal("Mane Style: "+appearanceData.maneStyle()), this.font);
        snoutButton = new TextImageButton(this.width / 2 -20, this.height / 2 +100, 86, 29, OPTION_SPRITES, button ->{
            updateTextureA(player, withSnout(BasicUtilities
                    .loopingInt(1,appearanceData.snout()),appearanceData));}, Component.literal("Snout: "+appearanceData.snout()), this.font);
        eyesButton = new TextImageButton(this.width / 2 +60, this.height / 2 +100, 86, 29, OPTION_SPRITES, button ->{
            updateTextureA(player, withEyes(BasicUtilities
                    .loopingInt(9,appearanceData.eye()),appearanceData));}, Component.literal("Eyes: "+appearanceData.eye()), this.font);
        this.addRenderableWidget(maneStyleButton);
        this.addRenderableWidget(snoutButton);
        this.addRenderableWidget(eyesButton);

        heightSlider = new PonySlider(this.width / 2 -60, this.height / 2 - 100,100,20,Component.literal("Height"),
                0.75f,1.25f,1, value -> {updateTextureA(player,withHeight(value,appearanceData));});
        this.addRenderableWidget(heightSlider);
        wingSizeSlider = new PonySlider(this.width / 2 -60, this.height / 2 - 100,100,20,Component.literal("Wing Size"),
                0.75f,1.25f,1, value -> {updateTextureA(player,withWingSize(value,appearanceData));});
        this.addRenderableWidget(wingSizeSlider);

        coatPicker = new ColorPickerWidget(this.width / 2 + 62, this.height / 2-46, 120, 70, appearanceData.colors().get(0),
                newColor -> {updateTextureA(player, withColor(newColor,0,appearanceData));});
        manePicker = new ColorPickerWidget(this.width / 2 + 62, this.height / 2-46, 120, 70, appearanceData.colors().get(1),
                newColor -> {updateTextureA(player, withColor(newColor,1,appearanceData));});
        eyePicker = new ColorPickerWidget(this.width / 2 + 62, this.height / 2-46, 120, 70, appearanceData.colors().get(2),
                newColor -> {updateTextureA(player, withColor(newColor,2,appearanceData));});
        magicPicker = new ColorPickerWidget(this.width / 2 + 62, this.height / 2-46, 120, 70, appearanceData.colors().get(3),
                newColor -> {updateTextureA(player, withColor(newColor,3,appearanceData));});
        updateTab(TABS.body);
        pickers = List.of(magicPicker,manePicker,eyePicker,coatPicker);

        this.addRenderableWidget(manePicker);
        this.addRenderableWidget(coatPicker);
        this.addRenderableWidget(eyePicker);
        this.addRenderableWidget(magicPicker);
        this.addRenderableWidget(new TextImageButton(this.width / 2 +145, this.height / 2 + 100, 56, 29, CONFIRM_SPRITES, button -> {
            if (notSuperficial) {
                super.onClose();
            } else {
                choosePage(PAGES.MARK);
            }}, Component.literal("Confirm"), this.font));
        if (!notSuperficial) {
            this.addRenderableWidget(new TextImageButton(this.width / 2 -145, this.height / 2 + 100, 56, 29, CONFIRM_SPRITES, button -> {
                choosePage(PAGES.RACE);}, Component.literal("Back"), this.font));
        }
    }

    private void buildPageThree() {
        clearWidgets();

        lastConfirm = new TextImageButton(this.width / 2 +145, this.height / 2 + 100, 56, 29, CONFIRM_SPRITES, button -> {
            CutieMarkManager.discoverCutieMarkServer(player, false);
            super.onClose();}, Component.literal("Confirm"), this.font);
        this.addRenderableWidget(new TextImageButton(this.width / 2 -145, this.height / 2 + 100, 56, 29, CONFIRM_SPRITES, button -> {
            choosePage(PAGES.CREATOR);}, Component.literal("Back"), this.font));
        this.addRenderableWidget(lastConfirm);
        this.addRenderableWidget(new TextImageButton(this.width / 2 -175, this.height / 2 - 10, 86, 29, OPTION_SPRITES, button ->{
            CutieMarkManager.changeCutieMark(player, PonyData.CUTIE_MARKS.MINING);}, Component.literal("Mining"), this.font));
        this.addRenderableWidget(new TextImageButton(this.width / 2 -175, this.height / 2 + 25, 86, 29, OPTION_SPRITES, button ->{
            CutieMarkManager.changeCutieMark(player, PonyData.CUTIE_MARKS.EXPLORING);}, Component.literal("Exploring"), this.font));
        this.addRenderableWidget(new TextImageButton(this.width / 2 -175, this.height / 2 - 45, 86, 29, OPTION_SPRITES, button ->{
            CutieMarkManager.changeCutieMark(player, PonyData.CUTIE_MARKS.BUILDING);}, Component.literal("Building"), this.font));
    }

    private Component raceDescription() {
        return switch (selectedRace) {
            case UNICORN -> Component.translatable("creator.unicorn.desc");
            case PEGASUS -> Component.translatable("creator.pegasus.desc");
            case EARTH -> Component.translatable("creator.earth.desc");
        };
    }

    private void updateTab(TABS newTab) {
        coatPicker.visible = newTab==TABS.body;
        coatPicker.active = newTab==TABS.body;
        heightSlider.visible = newTab==TABS.body;
        heightSlider.active = newTab==TABS.body;
        manePicker.visible = newTab==TABS.mane;
        manePicker.active = newTab==TABS.mane;
        maneStyleButton.visible = newTab==TABS.mane;
        maneStyleButton.active = newTab==TABS.mane;
        eyePicker.visible = newTab==TABS.eye;
        eyePicker.active = newTab==TABS.eye;
        eyesButton.visible = newTab==TABS.eye;
        eyesButton.active = newTab==TABS.eye;
        snoutButton.visible = newTab==TABS.eye;
        snoutButton.active = newTab==TABS.eye;
        magicPicker.visible = newTab==TABS.other && ponyData.race().canUseMagic();
        magicPicker.active = newTab==TABS.other && ponyData.race().canUseMagic();
        wingSizeSlider.visible = newTab==TABS.other && ponyData.race().canFly();
        wingSizeSlider.active = newTab==TABS.other && ponyData.race().canFly();
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        LocalPlayer playerRender = Minecraft.getInstance().player;
        assert playerRender!=null;
        player = playerRender;
        ponyData = player.getData(PonyAttachments.PONY_DATA);
        appearanceData = player.getData(PonyAttachments.APPEARANCE_DATA);

        switch (thisPage) {
            case RACE -> {
                guiGraphics.blit(DescriptionSprite,this.width / 2 + 62, this.height / 2-46,0,0,164,111,164,111);

                int textY = this.height/2-35;
                int maxWidth = 140;

                for (FormattedCharSequence line : this.font.split(raceDescription(), maxWidth)) {
                    guiGraphics.drawString(this.font, line, this.width/2+75, textY, 0xFFFFFF,true);
                    textY += this.font.lineHeight;
                }
            }
            case MARK -> {
                int textY = this.height/2-35;
                int maxWidth = 140;

                for (FormattedCharSequence line : this.font.split(Component.translatable("creator.mark.desc"), maxWidth)) {
                    guiGraphics.drawString(this.font, line, this.width/2+75, textY, 0xFFFFFF,true);
                    textY += this.font.lineHeight;
                }
            }
        }

        if (lastConfirm!=null) {
            lastConfirm.active = !ponyData.cutieMark().equals(PonyData.CUTIE_MARKS.ERROR);
        }

        InventoryScreen.renderEntityInInventoryFollowsMouse(guiGraphics, this.width / 2 - 90 , this.height / 2 - 90, this.width / 2 + 90,
                this.height / 2 + 90, 50, 0.0625F, mouseX, mouseY, player);
    }

    @Override
    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.renderBackground(guiGraphics, mouseX, mouseY, partialTick);

        switch (thisPage) {
            case CREATOR -> {
                if (!pickers.isEmpty()) {
                    for (ColorPickerWidget picker : pickers) {
                        if (picker.visible) {
                            guiGraphics.blit(ColorBoxSprite,this.width / 2 + 53, this.height / 2-54,0,0,
                                    138,101,138,101);
                        }
                    }
                }
            }
        }
    }

    private void updateText(AppearanceData data) {
        if (!(maneStyleButton ==null)) {
            removeWidget(maneStyleButton);
            maneStyleButton.setMessage(Component.literal("Mane Style: "+data.maneStyle()));
            addRenderableWidget(maneStyleButton);
        }
        if (!(snoutButton ==null)) {
            removeWidget(snoutButton);
            snoutButton.setMessage(Component.literal("Snout: "+data.snout()));
            addRenderableWidget(snoutButton);
        }
        if (!(eyesButton ==null)) {
            removeWidget(eyesButton);
            eyesButton.setMessage(Component.literal("Eyes: "+data.eye()));
            addRenderableWidget(eyesButton);
        }
    }

    public void updateTextureP(Player player, PonyData data) {
        PacketDistributor.sendToServer(new PonyDataPayload(data));
        PlayerPonyTextureManager.createTexture((AbstractClientPlayer) player);
    }
    public void updateTextureA(Player player, AppearanceData data) {
        PacketDistributor.sendToServer(new AppearanceDataPayload(data));
        PlayerPonyTextureManager.createTexture((AbstractClientPlayer) player);
        updateText(data);
    }

    public PonyData withRace(PonyData.RACES newRace, PonyData curData) {
        return new PonyData(newRace, curData.cutieMark(),curData.discoveredCM());
    }
    public AppearanceData withManeStyle(int newStyle, AppearanceData curData) {
        return new AppearanceData(newStyle, curData.colors(), curData.wing_size(),curData.height(),curData.eye(),curData.snout());
    }
    public AppearanceData withSnout(int newSnout, AppearanceData curData) {
        return new AppearanceData(curData.maneStyle(), curData.colors(), curData.wing_size(),curData.height(),curData.eye(),newSnout);
    }
    public AppearanceData withColor(int newColor, int index, AppearanceData curData) {
        List<Integer> newColors = curData.colors();
        newColors.set(index,newColor);
        return new AppearanceData(curData.maneStyle(), newColors, curData.wing_size(),curData.height(),curData.eye(),curData.snout());
    }
    public AppearanceData withHeight(float newHeight, AppearanceData curData) {
        player.refreshDimensions();
        return new AppearanceData(curData.maneStyle(), curData.colors(), curData.wing_size(),newHeight,curData.eye(),curData.snout());
    }
    public AppearanceData withWingSize(float newSize, AppearanceData curData) {
        return new AppearanceData(curData.maneStyle(), curData.colors(), newSize,curData.height(),curData.eye(), curData.snout());
    }
    public AppearanceData withEyes(int newEyes, AppearanceData curData) {
        return new AppearanceData(curData.maneStyle(), curData.colors(), curData.wing_size(),curData.height(),newEyes,curData.snout());
    }
}
