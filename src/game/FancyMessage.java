package game;

/**
 * Fancy messages used to print the game title
 * Font obtained from: <a href="https://patorjk.com/software/taag/#p=display&f=Georgia11&t=">link</a>
 * Font: Georgia11
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 */
public class FancyMessage {
    public static String TITLE =
            "`7MM\"\"\"YMM  `7MMF'      `7MM\"\"\"Yb. `7MM\"\"\"YMM  `7MN.   `7MF'    MMP\"\"MM\"\"YMM `7MMF'  `7MMF'`7MMF'`7MN.   `7MF' .g8\"\"\"bgd  \n" +
                    "  MM    `7    MM          MM    `Yb. MM    `7    MMN.    M      P'   MM   `7   MM      MM    MM    MMN.    M .dP'     `M  \n" +
                    "  MM   d      MM          MM     `Mb MM   d      M YMb   M           MM        MM      MM    MM    M YMb   M dM'       `  \n" +
                    "  MMmmMM      MM          MM      MM MMmmMM      M  `MN. M           MM        MMmmmmmmMM    MM    M  `MN. M MM           \n" +
                    "  MM   Y  ,   MM      ,   MM     ,MP MM   Y  ,   M   `MM.M           MM        MM      MM    MM    M   `MM.M MM.    `7MMF'\n" +
                    "  MM     ,M   MM     ,M   MM    ,dP' MM     ,M   M     YMM           MM        MM      MM    MM    M     YMM `Mb.     MM  \n" +
                    ".JMMmmmmMMM .JMMmmmmMMM .JMMmmmdP' .JMMmmmmMMM .JML.    YM         .JMML.    .JMML.  .JMML..JMML..JML.    YM   `\"bmmmdPY  \n";

    public static String YOU_DIED =
            "`YMM'   `MM' .g8\"\"8q. `7MMF'   `7MF'    `7MM\"\"\"Yb. `7MMF'`7MM\"\"\"YMM  `7MM\"\"\"Yb.   \n" +
                    "  VMA   ,V .dP'    `YM. MM       M        MM    `Yb. MM    MM    `7    MM    `Yb. \n" +
                    "   VMA ,V  dM'      `MM MM       M        MM     `Mb MM    MM   d      MM     `Mb \n" +
                    "    VMMP   MM        MM MM       M        MM      MM MM    MMmmMM      MM      MM \n" +
                    "     MM    MM.      ,MP MM       M        MM     ,MP MM    MM   Y  ,   MM     ,MP \n" +
                    "     MM    `Mb.    ,dP' YM.     ,M        MM    ,dP' MM    MM     ,M   MM    ,dP' \n" +
                    "   .JMML.    `\"bmmd\"'    `bmmmmd\"'      .JMMmmmdP' .JMML..JMMmmmmMMM .JMMmmmdP'   \n";

    public static String BELURAT_SEWERS =
                " \n" +
                        "                                                                                                                          \n" +
                        "                     ,,                                                                                                   \n" +
                        "`7MM\"\"\"Yp,         `7MM                              mm        .M\"\"\"bgd                                                   \n" +
                        "  MM    Yb           MM                              MM       ,MI    \"Y                                                   \n" +
                        "  MM    dP  .gP\"Ya   MM `7MM  `7MM  `7Mb,od8 ,6\"Yb.mmMMmm     `MMb.      .gP\"Ya `7M'    ,A    `MF'.gP\"Ya `7Mb,od8 ,pP\"Ybd \n" +
                        "  MM\"\"\"bg. ,M'   Yb  MM   MM    MM    MM' \"'8)   MM  MM         `YMMNq. ,M'   Yb  VA   ,VAA   ,V ,M'   Yb  MM' \"' 8I   `\" \n" +
                        "  MM    `Y 8M\"\"\"\"\"\"  MM   MM    MM    MM     ,pm9MM  MM       .     `MM 8M\"\"\"\"\"\"   VA ,V  VA ,V  8M\"\"\"\"\"\"  MM     `YMMMa. \n" +
                        "  MM    ,9 YM.    ,  MM   MM    MM    MM    8M   MM  MM       Mb     dM YM.    ,    VVV    VVV   YM.    ,  MM     L.   I8 \n" +
                        ".JMMmmmd9   `Mbmmd'.JMML. `Mbod\"YML..JMML.  `Moo9^Yo.`Mbmo    P\"Ybmmd\"   `Mbmmd'     W      W     `Mbmmd'.JMML.   M9mmmP' \n" +
                        "                                                                                                                          \n" +
                        "                                                                                                                          \n";
    public static String BELURAT_TOWER =
            "\n" +
                    "                                                                                                                                                                                                               \n" +
                    "                     ,,                                                                                                                                  ,,                                                    \n" +
                    "`7MM\"\"\"Yp,         `7MM                              mm          MMP\"\"MM\"\"YMM                                           .M\"\"\"bgd           mm     mm   `7MM                                              mm    \n" +
                    "  MM    Yb           MM                              MM          P'   MM   `7                                          ,MI    \"Y           MM     MM     MM                                              MM    \n" +
                    "  MM    dP  .gP\"Ya   MM `7MM  `7MM  `7Mb,od8 ,6\"Yb.mmMMmm             MM  ,pW\"Wq.`7M'    ,A    `MF'.gP\"Ya `7Mb,od8     `MMb.      .gP\"Ya mmMMmm mmMMmm   MM  .gP\"Ya `7MMpMMMb.pMMMb.  .gP\"Ya `7MMpMMMb.mmMMmm  \n" +
                    "  MM\"\"\"bg. ,M'   Yb  MM   MM    MM    MM' \"'8)   MM  MM               MM 6W'   `Wb VA   ,VAA   ,V ,M'   Yb  MM' \"'       `YMMNq. ,M'   Yb  MM     MM     MM ,M'   Yb  MM    MM    MM ,M'   Yb  MM    MM  MM    \n" +
                    "  MM    `Y 8M\"\"\"\"\"\"  MM   MM    MM    MM     ,pm9MM  MM               MM 8M     M8  VA ,V  VA ,V  8M\"\"\"\"\"\"  MM         .     `MM 8M\"\"\"\"\"\"  MM     MM     MM 8M\"\"\"\"\"\"  MM    MM    MM 8M\"\"\"\"\"\"  MM    MM  MM    \n" +
                    "  MM    ,9 YM.    ,  MM   MM    MM    MM    8M   MM  MM   ,,          MM YA.   ,A9   VVV    VVV   YM.    ,  MM         Mb     dM YM.    ,  MM     MM     MM YM.    ,  MM    MM    MM YM.    ,  MM    MM  MM    \n" +
                    ".JMMmmmd9   `Mbmmd'.JMML. `Mbod\"YML..JMML.  `Moo9^Yo.`Mbmodg        .JMML.`Ybmd9'     W      W     `Mbmmd'.JMML.       P\"Ybmmd\"   `Mbmmd'  `Mbmo  `Mbmo.JMML.`Mbmmd'.JMML  JMML  JMML.`Mbmmd'.JMML  JMML.`Mbmo \n" +
                    "                                                          ,j                                                                                                                                                   \n" +
                    "                                                         ,'                                                                                                                                                    \n";




}

