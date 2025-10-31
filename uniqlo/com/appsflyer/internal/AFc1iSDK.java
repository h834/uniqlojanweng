package com.appsflyer.internal;

import android.view.ViewConfiguration;
import com.facebook.stetho.dumpapp.Framer;
import com.facebook.stetho.server.http.HttpStatus;
import com.facebook.stetho.websocket.CloseCodes;
import com.facebook.stetho.websocket.Frame;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes.dex */
public class AFc1iSDK {
    public static final byte[] $$a = null;
    public static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    private static byte[] AFLogger$LogLevel;
    private static final Map<String, Object> AFPurchaseDetails;
    public static final Map<Integer, Object> afDebugLog;
    private static Object afErrorLogForExcManagerOnly;
    private static byte[] afLogForce;
    private static long getCurrency;
    private static Object getLevel;
    private static byte getPurchaseType;

    private static String $$c(short s10, int i10, int i11) {
        boolean z10;
        int i12;
        int i13;
        int i14;
        int i15 = $10;
        boolean z11 = true;
        int i16 = (i15 ^ 103) + ((i15 & 103) << 1);
        int i17 = i16 % 128;
        $11 = i17;
        int i18 = i16 % 2;
        int i19 = ((s10 | (-21)) << 1) - (s10 ^ (-21));
        int i20 = (i19 ^ 22) + ((i19 & 22) << 1);
        int i21 = -i11;
        int i22 = ((i21 | 1031) << 1) - (i21 ^ 1031);
        int i23 = -i10;
        int i24 = ((i23 | 119) << 1) - (i23 ^ 119);
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[i20];
        int i25 = i20 - 1;
        if (bArr == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            i13 = i22;
            i12 = 0;
            i14 = i24;
        } else {
            int i26 = (i17 & 17) + (i17 | 17);
            $10 = i26 % 128;
            int i27 = i26 % 2;
            i12 = 0;
            int i28 = -i24;
            i13 = i22 + 1;
            int i29 = ((i22 & i28) + (i28 | i22)) - 2;
            int i30 = $10 + 115;
            $11 = i30 % 128;
            int i31 = i30 % 2;
            i14 = i29;
        }
        while (true) {
            bArr2[i12] = (byte) i14;
            int i32 = ((i12 | 1) << 1) - (i12 ^ 1);
            if (i12 == i25) {
                break;
            }
            byte b9 = bArr[i13];
            int i33 = ($11 + 30) - 1;
            $10 = i33 % 128;
            int i34 = i33 % 2;
            i12 = i32;
            int i35 = -b9;
            i13++;
            int i36 = ((i14 & i35) + (i35 | i14)) - 2;
            int i37 = $10 + 115;
            $11 = i37 % 128;
            int i38 = i37 % 2;
            i14 = i36;
        }
        String str = new String(bArr2, 0);
        int i39 = ($11 + 106) - 1;
        $10 = i39 % 128;
        if (i39 % 2 != 0) {
            z11 = false;
        }
        if (z11) {
            return str;
        }
        int i40 = 52 / 0;
        return str;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:(2:1168|1169)|(18:1171|89|(9:158|159|160|161|162|163|164|165|(27:167|(9:970|971|972|973|974|975|976|(2:(1:978)(1:1140)|(15:(1:981)(1:1137)|(1:983)(2:(1:1130)(1:1136)|(1:(1:1133)(1:1134))(1:1135))|984|985|986|987|988|(11:(1:990)(1:1124)|991|(1:1016)(3:993|(7:995|996|997|(1:999)(1:1006)|(1:1001)(1:1005)|1002|1003)(6:1007|1008|1009|1010|1011|1012)|1004)|1147|1123|154|117|118|119|(4:120|(0)(0)|(0)(0)|126)|(0)(0))|1017|(1:1019)(1:1119)|1020|(7:1022|1023|1024|1025|1026|1027|1028)(2:1042|(4:1044|1045|1046|1047)(9:(4:1056|1057|1058|1059)(11:1067|1068|1069|1070|1071|1072|1073|1074|1075|1076|1031)|1147|1123|154|117|118|119|(4:120|(0)(0)|(0)(0)|126)|(0)(0)))|1029|1030|1031)(1:1138))|1139)(1:169)|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|(20:194|195|196|197|198|199|200|(1:202)(1:924)|(25:204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|221|222|223|224|225|226|227|228)(42:836|837|838|839|840|841|842|843|844|845|846|847|848|849|850|851|852|853|854|855|856|857|858|859|860|861|862|863|864|865|866|867|868|869|870|871|872|873|874|875|876|877)|229|230|231|232|233|234|235|236|(44:238|(1:240)(1:585)|(1:242)(1:584)|243|(1:245)(1:583)|246|247|248|249|(3:251|252|253)|261|262|263|(6:265|266|267|268|269|(4:271|272|273|274)(1:282))|539|283|284|285|286|287|288|289|290|291|292|293|294|295|296|297|298|299|300|301|302|303|304|305|306|307|308|309|(5:311|312|313|314|315)|322)(59:586|587|588|589|590|591|592|593|594|595|596|597|598|599|600|601|602|(5:603|604|605|(1:607)(1:768)|(6:609|610|611|(1:613)(1:766)|614|(9:616|617|618|619|620|621|622|623|624)(1:638))(1:767))|639|640|641|642|643|644|645|646|647|648|649|650|651|652|653|654|655|656|657|658|659|660|661|662|663|664|665|666|667|668|669|670|671|672|673|674|675|(4:(0)(0)|678|(0)(0)|683)|708|709|(0))|(0)(0)|361)))(1:91)|92|93|94|95|96|97|98|99|100|101|102|103|104|105|107)|1167|(0)(0)|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|(20:194|195|196|197|198|199|200|(0)(0)|(0)(0)|229|230|231|232|233|234|235|236|(0)(0)|(0)(0)|361)) */
    /* JADX WARN: Can't wrap try/catch for region: R(32:(2:1223|1224)|(31:1219|1220|(0)|16|(0)|18|19|(0)|(0)(0)|(0)|52|53|54|55|56|(0)(0)|59|(0)(0)|62|63|64|(0)(0)|67|(0)(0)|70|(0)(0)|73|74|(0)|1180|1181)|14|(0)|16|(0)|18|19|(0)|(0)(0)|(0)|52|53|54|55|56|(0)(0)|59|(0)(0)|62|63|64|(0)(0)|67|(0)(0)|70|(0)(0)|73|74|(0)|1180|1181) */
    /* JADX WARN: Can't wrap try/catch for region: R(33:1223|1224|(31:1219|1220|(0)|16|(0)|18|19|(0)|(0)(0)|(0)|52|53|54|55|56|(0)(0)|59|(0)(0)|62|63|64|(0)(0)|67|(0)(0)|70|(0)(0)|73|74|(0)|1180|1181)|14|(0)|16|(0)|18|19|(0)|(0)(0)|(0)|52|53|54|55|56|(0)(0)|59|(0)(0)|62|63|64|(0)(0)|67|(0)(0)|70|(0)(0)|73|74|(0)|1180|1181) */
    /* JADX WARN: Code restructure failed: missing block: B:1192:0x0340, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0083, code lost:
    
        if (r2 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x037f, code lost:
    
        if (r12 != false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:968:0x19ab, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:969:0x19ac, code lost:
    
        r48 = r8;
        r29 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:1157:0x03d7 A[Catch: all -> 0x03d9, TryCatch #97 {all -> 0x03d9, blocks: (B:1155:0x03d1, B:1157:0x03d7, B:1158:0x03d8), top: B:1154:0x03d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:1158:0x03d8 A[Catch: all -> 0x03d9, TRY_LEAVE, TryCatch #97 {all -> 0x03d9, blocks: (B:1155:0x03d1, B:1157:0x03d7, B:1158:0x03d8), top: B:1154:0x03d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:1183:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:1184:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:1185:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:1187:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:1190:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:1193:0x0195 A[Catch: Exception -> 0x1abe, TRY_LEAVE, TryCatch #68 {Exception -> 0x1abe, blocks: (B:3:0x001e, B:8:0x0040, B:24:0x0130, B:31:0x0189, B:33:0x018f, B:35:0x0190, B:42:0x0211, B:48:0x0262, B:50:0x0268, B:51:0x0269, B:52:0x026a, B:55:0x02d4, B:64:0x0321, B:70:0x0333, B:73:0x033c, B:81:0x0354, B:131:0x19f5, B:134:0x1a8c, B:136:0x1a01, B:144:0x1a53, B:146:0x1a59, B:147:0x1a5a, B:124:0x19df, B:126:0x1a5b, B:1193:0x0195, B:1201:0x1aab, B:1203:0x1ab2, B:1204:0x1ab3, B:1207:0x1ab5, B:1209:0x1abc, B:1210:0x1abd, B:139:0x1a1c, B:140:0x1a50, B:44:0x0224, B:27:0x0161, B:1198:0x01e8, B:1196:0x01b0), top: B:2:0x001e, inners: #26, #38, #59, #81, #85 }] */
    /* JADX WARN: Removed duplicated region for block: B:1211:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1215:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1219:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x19d8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x19df A[Catch: Exception -> 0x1abe, TRY_ENTER, TRY_LEAVE, TryCatch #68 {Exception -> 0x1abe, blocks: (B:3:0x001e, B:8:0x0040, B:24:0x0130, B:31:0x0189, B:33:0x018f, B:35:0x0190, B:42:0x0211, B:48:0x0262, B:50:0x0268, B:51:0x0269, B:52:0x026a, B:55:0x02d4, B:64:0x0321, B:70:0x0333, B:73:0x033c, B:81:0x0354, B:131:0x19f5, B:134:0x1a8c, B:136:0x1a01, B:144:0x1a53, B:146:0x1a59, B:147:0x1a5a, B:124:0x19df, B:126:0x1a5b, B:1193:0x0195, B:1201:0x1aab, B:1203:0x1ab2, B:1204:0x1ab3, B:1207:0x1ab5, B:1209:0x1abc, B:1210:0x1abd, B:139:0x1a1c, B:140:0x1a50, B:44:0x0224, B:27:0x0161, B:1198:0x01e8, B:1196:0x01b0), top: B:2:0x001e, inners: #26, #38, #59, #81, #85 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x19f4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x1a01 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x19dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x19da  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0cb7 A[Catch: all -> 0x0b20, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0b20, blocks: (B:228:0x0ae1, B:238:0x0cb7, B:571:0x1161, B:573:0x1163, B:575:0x116a, B:576:0x116b, B:579:0x116d, B:581:0x1174, B:582:0x1175, B:309:0x0fe7, B:315:0x1014, B:318:0x1018, B:320:0x101f, B:321:0x1020, B:492:0x1025, B:494:0x102c, B:495:0x102d, B:498:0x102f, B:500:0x1036, B:501:0x1037, B:711:0x14aa, B:746:0x134a, B:748:0x1350, B:749:0x1351, B:755:0x130a, B:757:0x1310, B:758:0x1311, B:628:0x12a8, B:630:0x12ae, B:631:0x12af, B:808:0x0b08, B:810:0x0b0f, B:811:0x0b10, B:827:0x0b12, B:829:0x0b1e, B:830:0x0b1f, B:308:0x0fbb, B:305:0x0f8a, B:253:0x0d17, B:568:0x1135, B:565:0x10f6, B:257:0x0d4a, B:259:0x0d50, B:260:0x0d51, B:549:0x107a, B:558:0x10ee, B:560:0x10f4, B:561:0x10f5, B:263:0x0d54, B:265:0x0d5a, B:278:0x0e1f, B:280:0x0e25, B:281:0x0e26, B:535:0x0e28, B:537:0x0e2f, B:538:0x0e30, B:292:0x0ece, B:297:0x0f38, B:302:0x0f6b, B:505:0x103a, B:507:0x1040, B:508:0x1041, B:511:0x1043, B:513:0x104a, B:514:0x104b, B:517:0x104d, B:519:0x1054, B:520:0x1055, B:523:0x1057, B:525:0x105e, B:526:0x105f, B:529:0x1061, B:531:0x1068, B:532:0x1069, B:543:0x106c, B:545:0x1072, B:546:0x1073, B:209:0x0a1c, B:314:0x0ff7), top: B:227:0x0ae1, inners: #2, #6, #18, #40, #48, #53, #118, #120 }] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x1592  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x15e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x1742 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x020f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x14ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:586:0x1176  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x1497  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x17a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x14a0 A[EDGE_INSN: B:707:0x14a0->B:708:0x14a0 BREAK  A[LOOP:5: B:676:0x1495->B:683:0x17b2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:711:0x14aa A[Catch: all -> 0x0b20, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0b20, blocks: (B:228:0x0ae1, B:238:0x0cb7, B:571:0x1161, B:573:0x1163, B:575:0x116a, B:576:0x116b, B:579:0x116d, B:581:0x1174, B:582:0x1175, B:309:0x0fe7, B:315:0x1014, B:318:0x1018, B:320:0x101f, B:321:0x1020, B:492:0x1025, B:494:0x102c, B:495:0x102d, B:498:0x102f, B:500:0x1036, B:501:0x1037, B:711:0x14aa, B:746:0x134a, B:748:0x1350, B:749:0x1351, B:755:0x130a, B:757:0x1310, B:758:0x1311, B:628:0x12a8, B:630:0x12ae, B:631:0x12af, B:808:0x0b08, B:810:0x0b0f, B:811:0x0b10, B:827:0x0b12, B:829:0x0b1e, B:830:0x0b1f, B:308:0x0fbb, B:305:0x0f8a, B:253:0x0d17, B:568:0x1135, B:565:0x10f6, B:257:0x0d4a, B:259:0x0d50, B:260:0x0d51, B:549:0x107a, B:558:0x10ee, B:560:0x10f4, B:561:0x10f5, B:263:0x0d54, B:265:0x0d5a, B:278:0x0e1f, B:280:0x0e25, B:281:0x0e26, B:535:0x0e28, B:537:0x0e2f, B:538:0x0e30, B:292:0x0ece, B:297:0x0f38, B:302:0x0f6b, B:505:0x103a, B:507:0x1040, B:508:0x1041, B:511:0x1043, B:513:0x104a, B:514:0x104b, B:517:0x104d, B:519:0x1054, B:520:0x1055, B:523:0x1057, B:525:0x105e, B:526:0x105f, B:529:0x1061, B:531:0x1068, B:532:0x1069, B:543:0x106c, B:545:0x1072, B:546:0x1073, B:209:0x0a1c, B:314:0x0ff7), top: B:227:0x0ae1, inners: #2, #6, #18, #40, #48, #53, #118, #120 }] */
    /* JADX WARN: Removed duplicated region for block: B:712:0x149a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:810:0x0b0f A[Catch: all -> 0x0b20, TryCatch #0 {all -> 0x0b20, blocks: (B:228:0x0ae1, B:238:0x0cb7, B:571:0x1161, B:573:0x1163, B:575:0x116a, B:576:0x116b, B:579:0x116d, B:581:0x1174, B:582:0x1175, B:309:0x0fe7, B:315:0x1014, B:318:0x1018, B:320:0x101f, B:321:0x1020, B:492:0x1025, B:494:0x102c, B:495:0x102d, B:498:0x102f, B:500:0x1036, B:501:0x1037, B:711:0x14aa, B:746:0x134a, B:748:0x1350, B:749:0x1351, B:755:0x130a, B:757:0x1310, B:758:0x1311, B:628:0x12a8, B:630:0x12ae, B:631:0x12af, B:808:0x0b08, B:810:0x0b0f, B:811:0x0b10, B:827:0x0b12, B:829:0x0b1e, B:830:0x0b1f, B:308:0x0fbb, B:305:0x0f8a, B:253:0x0d17, B:568:0x1135, B:565:0x10f6, B:257:0x0d4a, B:259:0x0d50, B:260:0x0d51, B:549:0x107a, B:558:0x10ee, B:560:0x10f4, B:561:0x10f5, B:263:0x0d54, B:265:0x0d5a, B:278:0x0e1f, B:280:0x0e25, B:281:0x0e26, B:535:0x0e28, B:537:0x0e2f, B:538:0x0e30, B:292:0x0ece, B:297:0x0f38, B:302:0x0f6b, B:505:0x103a, B:507:0x1040, B:508:0x1041, B:511:0x1043, B:513:0x104a, B:514:0x104b, B:517:0x104d, B:519:0x1054, B:520:0x1055, B:523:0x1057, B:525:0x105e, B:526:0x105f, B:529:0x1061, B:531:0x1068, B:532:0x1069, B:543:0x106c, B:545:0x1072, B:546:0x1073, B:209:0x0a1c, B:314:0x0ff7), top: B:227:0x0ae1, inners: #2, #6, #18, #40, #48, #53, #118, #120 }] */
    /* JADX WARN: Removed duplicated region for block: B:811:0x0b10 A[Catch: all -> 0x0b20, TryCatch #0 {all -> 0x0b20, blocks: (B:228:0x0ae1, B:238:0x0cb7, B:571:0x1161, B:573:0x1163, B:575:0x116a, B:576:0x116b, B:579:0x116d, B:581:0x1174, B:582:0x1175, B:309:0x0fe7, B:315:0x1014, B:318:0x1018, B:320:0x101f, B:321:0x1020, B:492:0x1025, B:494:0x102c, B:495:0x102d, B:498:0x102f, B:500:0x1036, B:501:0x1037, B:711:0x14aa, B:746:0x134a, B:748:0x1350, B:749:0x1351, B:755:0x130a, B:757:0x1310, B:758:0x1311, B:628:0x12a8, B:630:0x12ae, B:631:0x12af, B:808:0x0b08, B:810:0x0b0f, B:811:0x0b10, B:827:0x0b12, B:829:0x0b1e, B:830:0x0b1f, B:308:0x0fbb, B:305:0x0f8a, B:253:0x0d17, B:568:0x1135, B:565:0x10f6, B:257:0x0d4a, B:259:0x0d50, B:260:0x0d51, B:549:0x107a, B:558:0x10ee, B:560:0x10f4, B:561:0x10f5, B:263:0x0d54, B:265:0x0d5a, B:278:0x0e1f, B:280:0x0e25, B:281:0x0e26, B:535:0x0e28, B:537:0x0e2f, B:538:0x0e30, B:292:0x0ece, B:297:0x0f38, B:302:0x0f6b, B:505:0x103a, B:507:0x1040, B:508:0x1041, B:511:0x1043, B:513:0x104a, B:514:0x104b, B:517:0x104d, B:519:0x1054, B:520:0x1055, B:523:0x1057, B:525:0x105e, B:526:0x105f, B:529:0x1061, B:531:0x1068, B:532:0x1069, B:543:0x106c, B:545:0x1072, B:546:0x1073, B:209:0x0a1c, B:314:0x0ff7), top: B:227:0x0ae1, inners: #2, #6, #18, #40, #48, #53, #118, #120 }] */
    /* JADX WARN: Removed duplicated region for block: B:836:0x0b2a  */
    /* JADX WARN: Removed duplicated region for block: B:885:0x18ff A[Catch: all -> 0x194b, TryCatch #21 {all -> 0x194b, blocks: (B:691:0x17f9, B:700:0x1849, B:702:0x184f, B:703:0x1850, B:721:0x185a, B:723:0x1867, B:724:0x1868, B:735:0x187a, B:737:0x1883, B:738:0x1884, B:762:0x1886, B:764:0x1894, B:765:0x1895, B:771:0x1897, B:773:0x18a5, B:774:0x18a6, B:777:0x18a8, B:779:0x18b6, B:780:0x18b7, B:784:0x18bd, B:786:0x18ca, B:787:0x18cb, B:798:0x18d4, B:800:0x18e1, B:801:0x18e2, B:883:0x18f6, B:885:0x18ff, B:886:0x1900, B:900:0x1910, B:902:0x1919, B:903:0x191a, B:914:0x192b, B:916:0x1934, B:917:0x1935, B:927:0x1937, B:929:0x1949, B:930:0x194a, B:938:0x196b, B:940:0x1972, B:941:0x1973, B:947:0x1975, B:949:0x1987, B:950:0x1988, B:957:0x199c, B:959:0x19a9, B:960:0x19aa, B:199:0x095a, B:694:0x1811, B:695:0x1846, B:184:0x08d6, B:642:0x12b2, B:605:0x11f1, B:599:0x11cf), top: B:690:0x17f9, inners: #9, #15, #54, #58, #70, #79 }] */
    /* JADX WARN: Removed duplicated region for block: B:886:0x1900 A[Catch: all -> 0x194b, TryCatch #21 {all -> 0x194b, blocks: (B:691:0x17f9, B:700:0x1849, B:702:0x184f, B:703:0x1850, B:721:0x185a, B:723:0x1867, B:724:0x1868, B:735:0x187a, B:737:0x1883, B:738:0x1884, B:762:0x1886, B:764:0x1894, B:765:0x1895, B:771:0x1897, B:773:0x18a5, B:774:0x18a6, B:777:0x18a8, B:779:0x18b6, B:780:0x18b7, B:784:0x18bd, B:786:0x18ca, B:787:0x18cb, B:798:0x18d4, B:800:0x18e1, B:801:0x18e2, B:883:0x18f6, B:885:0x18ff, B:886:0x1900, B:900:0x1910, B:902:0x1919, B:903:0x191a, B:914:0x192b, B:916:0x1934, B:917:0x1935, B:927:0x1937, B:929:0x1949, B:930:0x194a, B:938:0x196b, B:940:0x1972, B:941:0x1973, B:947:0x1975, B:949:0x1987, B:950:0x1988, B:957:0x199c, B:959:0x19a9, B:960:0x19aa, B:199:0x095a, B:694:0x1811, B:695:0x1846, B:184:0x08d6, B:642:0x12b2, B:605:0x11f1, B:599:0x11cf), top: B:690:0x17f9, inners: #9, #15, #54, #58, #70, #79 }] */
    /* JADX WARN: Removed duplicated region for block: B:916:0x1934 A[Catch: all -> 0x194b, TryCatch #21 {all -> 0x194b, blocks: (B:691:0x17f9, B:700:0x1849, B:702:0x184f, B:703:0x1850, B:721:0x185a, B:723:0x1867, B:724:0x1868, B:735:0x187a, B:737:0x1883, B:738:0x1884, B:762:0x1886, B:764:0x1894, B:765:0x1895, B:771:0x1897, B:773:0x18a5, B:774:0x18a6, B:777:0x18a8, B:779:0x18b6, B:780:0x18b7, B:784:0x18bd, B:786:0x18ca, B:787:0x18cb, B:798:0x18d4, B:800:0x18e1, B:801:0x18e2, B:883:0x18f6, B:885:0x18ff, B:886:0x1900, B:900:0x1910, B:902:0x1919, B:903:0x191a, B:914:0x192b, B:916:0x1934, B:917:0x1935, B:927:0x1937, B:929:0x1949, B:930:0x194a, B:938:0x196b, B:940:0x1972, B:941:0x1973, B:947:0x1975, B:949:0x1987, B:950:0x1988, B:957:0x199c, B:959:0x19a9, B:960:0x19aa, B:199:0x095a, B:694:0x1811, B:695:0x1846, B:184:0x08d6, B:642:0x12b2, B:605:0x11f1, B:599:0x11cf), top: B:690:0x17f9, inners: #9, #15, #54, #58, #70, #79 }] */
    /* JADX WARN: Removed duplicated region for block: B:917:0x1935 A[Catch: all -> 0x194b, TryCatch #21 {all -> 0x194b, blocks: (B:691:0x17f9, B:700:0x1849, B:702:0x184f, B:703:0x1850, B:721:0x185a, B:723:0x1867, B:724:0x1868, B:735:0x187a, B:737:0x1883, B:738:0x1884, B:762:0x1886, B:764:0x1894, B:765:0x1895, B:771:0x1897, B:773:0x18a5, B:774:0x18a6, B:777:0x18a8, B:779:0x18b6, B:780:0x18b7, B:784:0x18bd, B:786:0x18ca, B:787:0x18cb, B:798:0x18d4, B:800:0x18e1, B:801:0x18e2, B:883:0x18f6, B:885:0x18ff, B:886:0x1900, B:900:0x1910, B:902:0x1919, B:903:0x191a, B:914:0x192b, B:916:0x1934, B:917:0x1935, B:927:0x1937, B:929:0x1949, B:930:0x194a, B:938:0x196b, B:940:0x1972, B:941:0x1973, B:947:0x1975, B:949:0x1987, B:950:0x1988, B:957:0x199c, B:959:0x19a9, B:960:0x19aa, B:199:0x095a, B:694:0x1811, B:695:0x1846, B:184:0x08d6, B:642:0x12b2, B:605:0x11f1, B:599:0x11cf), top: B:690:0x17f9, inners: #9, #15, #54, #58, #70, #79 }] */
    /* JADX WARN: Removed duplicated region for block: B:924:0x09a5  */
    /* JADX WARN: Removed duplicated region for block: B:959:0x19a9 A[Catch: all -> 0x194b, TryCatch #21 {all -> 0x194b, blocks: (B:691:0x17f9, B:700:0x1849, B:702:0x184f, B:703:0x1850, B:721:0x185a, B:723:0x1867, B:724:0x1868, B:735:0x187a, B:737:0x1883, B:738:0x1884, B:762:0x1886, B:764:0x1894, B:765:0x1895, B:771:0x1897, B:773:0x18a5, B:774:0x18a6, B:777:0x18a8, B:779:0x18b6, B:780:0x18b7, B:784:0x18bd, B:786:0x18ca, B:787:0x18cb, B:798:0x18d4, B:800:0x18e1, B:801:0x18e2, B:883:0x18f6, B:885:0x18ff, B:886:0x1900, B:900:0x1910, B:902:0x1919, B:903:0x191a, B:914:0x192b, B:916:0x1934, B:917:0x1935, B:927:0x1937, B:929:0x1949, B:930:0x194a, B:938:0x196b, B:940:0x1972, B:941:0x1973, B:947:0x1975, B:949:0x1987, B:950:0x1988, B:957:0x199c, B:959:0x19a9, B:960:0x19aa, B:199:0x095a, B:694:0x1811, B:695:0x1846, B:184:0x08d6, B:642:0x12b2, B:605:0x11f1, B:599:0x11cf), top: B:690:0x17f9, inners: #9, #15, #54, #58, #70, #79 }] */
    /* JADX WARN: Removed duplicated region for block: B:960:0x19aa A[Catch: all -> 0x194b, TRY_LEAVE, TryCatch #21 {all -> 0x194b, blocks: (B:691:0x17f9, B:700:0x1849, B:702:0x184f, B:703:0x1850, B:721:0x185a, B:723:0x1867, B:724:0x1868, B:735:0x187a, B:737:0x1883, B:738:0x1884, B:762:0x1886, B:764:0x1894, B:765:0x1895, B:771:0x1897, B:773:0x18a5, B:774:0x18a6, B:777:0x18a8, B:779:0x18b6, B:780:0x18b7, B:784:0x18bd, B:786:0x18ca, B:787:0x18cb, B:798:0x18d4, B:800:0x18e1, B:801:0x18e2, B:883:0x18f6, B:885:0x18ff, B:886:0x1900, B:900:0x1910, B:902:0x1919, B:903:0x191a, B:914:0x192b, B:916:0x1934, B:917:0x1935, B:927:0x1937, B:929:0x1949, B:930:0x194a, B:938:0x196b, B:940:0x1972, B:941:0x1973, B:947:0x1975, B:949:0x1987, B:950:0x1988, B:957:0x199c, B:959:0x19a9, B:960:0x19aa, B:199:0x095a, B:694:0x1811, B:695:0x1846, B:184:0x08d6, B:642:0x12b2, B:605:0x11f1, B:599:0x11cf), top: B:690:0x17f9, inners: #9, #15, #54, #58, #70, #79 }] */
    /* JADX WARN: Removed duplicated region for block: B:970:0x0481 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        Object obj;
        Object invoke;
        Object invoke2;
        Object invoke3;
        Class<String> cls;
        boolean z10;
        boolean[] zArr;
        String str;
        boolean z11;
        Object[] objArr;
        int i10;
        boolean z12;
        boolean[] zArr2;
        int i11;
        Class<String> cls2;
        boolean[] zArr3;
        boolean z13;
        Object obj2;
        boolean z14;
        Object obj3;
        Random random;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        int i12;
        StringBuilder sb2;
        int i13;
        byte[] bArr;
        Throwable cause;
        int i14;
        int i15;
        byte[] bArr2;
        Object obj13;
        int i16;
        int i17;
        Class cls3;
        String str2;
        Throwable cause2;
        Object[] objArr2;
        Class<?> cls4;
        Throwable cause3;
        InputStream inputStream;
        Object th2;
        boolean z15;
        byte[] bArr3;
        Object newInstance;
        int length;
        int i18;
        Class cls5;
        Object obj14;
        boolean z16;
        byte[] bArr4;
        Method declaredMethod;
        Throwable cause4;
        int i19;
        int i20;
        boolean z17;
        Throwable th3;
        Throwable cause5;
        int i21;
        boolean z18;
        init$0();
        getCurrency = -8064380860232794672L;
        getPurchaseType = (byte) 125;
        AFPurchaseDetails = new HashMap();
        afDebugLog = new HashMap();
        try {
            byte[] bArr5 = $$a;
            byte b9 = bArr5[307];
            byte b10 = bArr5[342];
            String $$c = $$c(b9, b10, (short) ((b10 ^ 233) | (b10 & 233)));
            int i22 = 0;
            int i23 = 1;
            String $$c2 = !(afErrorLogForExcManagerOnly != null) ? $$c(bArr5[186], bArr5[342], (short) ($$b & 54)) : null;
            try {
                obj = Class.forName($$c(bArr5[44], bArr5[350], (short) 297)).getMethod($$c(bArr5[437], bArr5[342], (short) 961), new Class[0]).invoke(null, null);
            } catch (Exception unused) {
                obj = null;
            }
            try {
                obj = Class.forName($$c(r9[320], r9[350], (short) 635)).getMethod($$c(r9[342], (byte) (-$$a[107]), (short) ($$b & 950)), new Class[0]).invoke(null, null);
            } catch (Exception unused2) {
            }
            if (obj != null) {
                try {
                    Class<?> cls6 = obj.getClass();
                    byte[] bArr6 = $$a;
                    byte b11 = bArr6[117];
                    byte b12 = (byte) (-bArr6[107]);
                    invoke = cls6.getMethod($$c(b11, b12, (short) (b12 | Framer.ENTER_FRAME_PREFIX)), null).invoke(obj, null);
                } catch (Exception unused3) {
                    invoke = null;
                    if (obj != null) {
                        try {
                            Class<?> cls7 = obj.getClass();
                            byte[] bArr7 = $$a;
                            byte b13 = bArr7[775];
                            byte b14 = (byte) (-bArr7[107]);
                            invoke2 = cls7.getMethod($$c(b13, b14, (short) ((b14 & 714) | (b14 ^ 714))), null).invoke(obj, null);
                        } catch (Exception unused4) {
                            invoke2 = null;
                            if (obj != null) {
                                try {
                                    invoke3 = obj.getClass().getMethod($$c(r13[117], (byte) (-$$a[107]), (short) 803), null).invoke(obj, null);
                                } catch (Exception unused5) {
                                    invoke3 = null;
                                    cls = String.class;
                                    if (invoke == null) {
                                    }
                                    if (invoke3 != null) {
                                    }
                                    if (invoke2 == null) {
                                    }
                                    byte[] bArr8 = $$a;
                                    short s10 = (short) 146;
                                    Object[] objArr3 = (Object[]) Array.newInstance(Class.forName($$c(bArr8[12], bArr8[21], s10)), 7);
                                    objArr3[0] = null;
                                    objArr3[1] = invoke2;
                                    objArr3[2] = invoke;
                                    objArr3[3] = invoke3;
                                    objArr3[4] = invoke2;
                                    objArr3[5] = invoke;
                                    objArr3[6] = invoke3;
                                    boolean[] zArr4 = {false, true, true, true, true, true, true};
                                    boolean[] zArr5 = {false, false, false, false, true, true, true};
                                    boolean[] zArr6 = {false, false, true, true, false, true, true};
                                    byte b15 = bArr8[574];
                                    byte b16 = bArr8[350];
                                    Class<?> cls8 = Class.forName($$c(b15, b16, (short) ((b16 ^ 904) | (b16 & 904))));
                                    i21 = cls8.getDeclaredField($$c(bArr8[119], (byte) (-bArr8[681]), (short) 476)).getInt(cls8);
                                    if (i21 < 34) {
                                    }
                                    if (i21 != 29) {
                                    }
                                    z18 = false;
                                    zArr6[0] = z18;
                                    zArr6[1] = (i21 >= 21 ? 'Q' : 'X') == 'Q';
                                    zArr6[4] = i21 >= 21;
                                    z10 = false;
                                    int i24 = 0;
                                    loop0: while (!z10) {
                                    }
                                }
                                cls = String.class;
                                if (invoke == null) {
                                    if (($$c2 == null ? (char) 31 : 'N') != 31) {
                                        StringBuilder sb3 = new StringBuilder();
                                        byte[] bArr9 = $$a;
                                        byte b17 = bArr9[117];
                                        byte b18 = (byte) (-bArr9[322]);
                                        sb3.append($$c(b17, b18, (short) ((b18 ^ 439) | (b18 & 439))));
                                        sb3.append($$c2);
                                        String sb4 = sb3.toString();
                                        int i25 = $10;
                                        int i26 = (i25 & 7) + (i25 | 7);
                                        $11 = i26 % 128;
                                        int i27 = i26 % 2;
                                        try {
                                            invoke = Class.forName($$c(bArr9[12], bArr9[21], (short) 146)).getDeclaredConstructor(cls).newInstance(sb4);
                                        } catch (Throwable th4) {
                                            Throwable cause6 = th4.getCause();
                                            if (cause6 == null) {
                                                throw th4;
                                            }
                                            throw cause6;
                                        }
                                    } else {
                                        invoke = null;
                                    }
                                }
                                if (invoke3 != null) {
                                    byte[] bArr10 = $$a;
                                    byte b19 = bArr10[21];
                                    String $$c3 = $$c(b19, b19, (short) 377);
                                    int i28 = $11;
                                    int i29 = (i28 ^ 1) + ((i28 & 1) << 1);
                                    $10 = i29 % 128;
                                    int i30 = i29 % 2;
                                    try {
                                        try {
                                            invoke3 = Class.forName($$c(bArr10[12], bArr10[21], (short) 146)).getDeclaredConstructor(cls).newInstance(Class.forName($$c(bArr10[122], bArr10[21], (short) 976)).getMethod($$c(bArr10[117], (byte) (-bArr10[107]), (short) 353), cls).invoke(null, $$c3));
                                        } catch (Throwable th5) {
                                            Throwable cause7 = th5.getCause();
                                            if (cause7 == null) {
                                                throw th5;
                                            }
                                            throw cause7;
                                        }
                                    } catch (Throwable th6) {
                                        Throwable cause8 = th6.getCause();
                                        if (cause8 == null) {
                                            throw th6;
                                        }
                                        throw cause8;
                                    }
                                }
                                if (invoke2 == null && invoke != null) {
                                    byte[] bArr11 = $$a;
                                    try {
                                        short s11 = (short) 146;
                                        invoke2 = Class.forName($$c(bArr11[12], bArr11[21], s11)).getDeclaredConstructor(Class.forName($$c(bArr11[12], bArr11[21], s11)), cls).newInstance(invoke, $$c(bArr11[60], bArr11[342], (short) 770));
                                    } catch (Throwable th7) {
                                        Throwable cause9 = th7.getCause();
                                        if (cause9 == null) {
                                            throw th7;
                                        }
                                        throw cause9;
                                    }
                                }
                                byte[] bArr82 = $$a;
                                short s102 = (short) 146;
                                Object[] objArr32 = (Object[]) Array.newInstance(Class.forName($$c(bArr82[12], bArr82[21], s102)), 7);
                                objArr32[0] = null;
                                objArr32[1] = invoke2;
                                objArr32[2] = invoke;
                                objArr32[3] = invoke3;
                                objArr32[4] = invoke2;
                                objArr32[5] = invoke;
                                objArr32[6] = invoke3;
                                boolean[] zArr42 = {false, true, true, true, true, true, true};
                                boolean[] zArr52 = {false, false, false, false, true, true, true};
                                boolean[] zArr62 = {false, false, true, true, false, true, true};
                                byte b152 = bArr82[574];
                                byte b162 = bArr82[350];
                                Class<?> cls82 = Class.forName($$c(b152, b162, (short) ((b162 ^ 904) | (b162 & 904))));
                                i21 = cls82.getDeclaredField($$c(bArr82[119], (byte) (-bArr82[681]), (short) 476)).getInt(cls82);
                                boolean z19 = i21 < 34;
                                if (i21 != 29) {
                                    int i31 = $11 + 101;
                                    $10 = i31 % 128;
                                    int i32 = i31 % 2;
                                } else if (i21 >= 26) {
                                    z18 = true;
                                    zArr62[0] = z18;
                                    zArr62[1] = (i21 >= 21 ? 'Q' : 'X') == 'Q';
                                    zArr62[4] = i21 >= 21;
                                    z10 = false;
                                    int i242 = 0;
                                    loop0: while (!z10) {
                                        if ((i242 < 9 ? 'A' : (char) 16) != 'A') {
                                            return;
                                        }
                                        if ((zArr62[i242] ? i22 : i23) != i23) {
                                            int i33 = ($10 + 38) - i23;
                                            $11 = i33 % 128;
                                            if (i33 % 2 == 0) {
                                                try {
                                                    z13 = zArr42[i242];
                                                    obj2 = objArr32[i242];
                                                    z14 = zArr52[i242];
                                                    int i34 = 29 / 0;
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    zArr = zArr42;
                                                    str = $$c;
                                                    z11 = z10;
                                                    objArr = objArr32;
                                                    z12 = z19;
                                                    zArr2 = zArr62;
                                                    i11 = i242;
                                                    cls2 = cls;
                                                    zArr3 = zArr52;
                                                    obj3 = th;
                                                    i19 = 1;
                                                    i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                    while (true) {
                                                        if ((i20 < 7 ? i19 : 0) != i19) {
                                                        }
                                                        i20++;
                                                        i19 = 1;
                                                    }
                                                    if (z17) {
                                                    }
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (z13) {
                                                                            Object obj15 = obj2;
                                                                            if (obj15 != null) {
                                                                                try {
                                                                                    byte[] bArr12 = $$a;
                                                                                    zArr = zArr42;
                                                                                    try {
                                                                                        str = $$c;
                                                                                        try {
                                                                                            if (((Boolean) Class.forName($$c(bArr12[12], bArr12[21], s102)).getMethod($$c(bArr12[29], bArr12[342], (short) ($$b & 982)), null).invoke(obj15, null)).booleanValue()) {
                                                                                                z11 = z10;
                                                                                                obj2 = obj15;
                                                                                                if (z13) {
                                                                                                    objArr = objArr32;
                                                                                                    zArr2 = zArr62;
                                                                                                    zArr3 = zArr52;
                                                                                                    obj8 = null;
                                                                                                    obj9 = null;
                                                                                                    obj10 = null;
                                                                                                    obj11 = null;
                                                                                                } else {
                                                                                                    try {
                                                                                                        random = new Random();
                                                                                                        try {
                                                                                                            byte[] bArr13 = $$a;
                                                                                                            Class<?> cls9 = Class.forName($$c(bArr13[122], bArr13[21], (short) 976));
                                                                                                            byte b20 = (byte) (-bArr13[107]);
                                                                                                            byte b21 = bArr13[342];
                                                                                                            random.setSeed(((Long) cls9.getMethod($$c(b20, b21, (short) ((b21 ^ 73) | (b21 & 73))), null).invoke(null, null)).longValue() ^ (-1560264313));
                                                                                                            obj4 = null;
                                                                                                            obj5 = null;
                                                                                                            obj6 = null;
                                                                                                            obj7 = null;
                                                                                                        } catch (Throwable th9) {
                                                                                                            Throwable cause10 = th9.getCause();
                                                                                                            if (cause10 == null) {
                                                                                                                throw th9;
                                                                                                            }
                                                                                                            throw cause10;
                                                                                                        }
                                                                                                    } catch (Throwable th10) {
                                                                                                        th = th10;
                                                                                                        objArr = objArr32;
                                                                                                    }
                                                                                                    while (true) {
                                                                                                        if (!(obj4 == null)) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (obj5 == null) {
                                                                                                            obj12 = obj4;
                                                                                                            i12 = 6;
                                                                                                        } else {
                                                                                                            if (!(obj6 != null)) {
                                                                                                                int i35 = $11 + 19;
                                                                                                                obj12 = obj4;
                                                                                                                $10 = i35 % 128;
                                                                                                                int i36 = i35 % 2;
                                                                                                                i12 = 5;
                                                                                                            } else if (obj7 == null) {
                                                                                                                obj12 = obj4;
                                                                                                                i12 = 4;
                                                                                                            } else {
                                                                                                                obj12 = obj4;
                                                                                                                i12 = 3;
                                                                                                            }
                                                                                                        }
                                                                                                        objArr = objArr32;
                                                                                                        try {
                                                                                                            sb2 = new StringBuilder((i12 ^ 1) + ((i12 & 1) << 1));
                                                                                                            sb2.append('.');
                                                                                                            i13 = 0;
                                                                                                        } catch (Throwable th11) {
                                                                                                            th = th11;
                                                                                                            zArr2 = zArr62;
                                                                                                            zArr3 = zArr52;
                                                                                                            obj3 = th;
                                                                                                            z12 = z19;
                                                                                                            i11 = i242;
                                                                                                            cls2 = cls;
                                                                                                            i19 = 1;
                                                                                                            i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                            while (true) {
                                                                                                                if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                }
                                                                                                                i20++;
                                                                                                                i19 = 1;
                                                                                                            }
                                                                                                            if (z17) {
                                                                                                            }
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            int i37 = i12;
                                                                                                            zArr3 = zArr52;
                                                                                                            if ((i13 < i12 ? 'P' : (char) 17) != 'P') {
                                                                                                                try {
                                                                                                                    break;
                                                                                                                } catch (Throwable th12) {
                                                                                                                    th = th12;
                                                                                                                    zArr2 = zArr62;
                                                                                                                    obj3 = th;
                                                                                                                    z12 = z19;
                                                                                                                    i11 = i242;
                                                                                                                    cls2 = cls;
                                                                                                                    i19 = 1;
                                                                                                                    i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                    while (true) {
                                                                                                                        if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                        }
                                                                                                                        i20++;
                                                                                                                        i19 = 1;
                                                                                                                    }
                                                                                                                    if (z17) {
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                Object obj16 = obj5;
                                                                                                                Object obj17 = obj6;
                                                                                                                Object obj18 = obj7;
                                                                                                                zArr2 = zArr62;
                                                                                                                int i38 = $10 + 69;
                                                                                                                $11 = i38 % 128;
                                                                                                                int i39 = i38 % 2;
                                                                                                                if (z14) {
                                                                                                                    try {
                                                                                                                        int nextInt = random.nextInt(26);
                                                                                                                        sb2.append((char) (!random.nextBoolean() ? (96 - (~(-(-nextInt)))) - 1 : (nextInt | 65) + (nextInt & 65)));
                                                                                                                    } catch (Throwable th13) {
                                                                                                                        th = th13;
                                                                                                                        obj3 = th;
                                                                                                                        z12 = z19;
                                                                                                                        i11 = i242;
                                                                                                                        cls2 = cls;
                                                                                                                        i19 = 1;
                                                                                                                        i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                        while (true) {
                                                                                                                            if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                            }
                                                                                                                            i20++;
                                                                                                                            i19 = 1;
                                                                                                                        }
                                                                                                                        if (z17) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    try {
                                                                                                                        int nextInt2 = random.nextInt(12);
                                                                                                                        sb2.append((char) ((nextInt2 & 8192) + (nextInt2 | 8192)));
                                                                                                                    } catch (Throwable th14) {
                                                                                                                        th = th14;
                                                                                                                        z12 = z19;
                                                                                                                        i11 = i242;
                                                                                                                        cls2 = cls;
                                                                                                                        obj3 = th;
                                                                                                                        i19 = 1;
                                                                                                                        i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                        while (true) {
                                                                                                                            if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                            }
                                                                                                                            i20++;
                                                                                                                            i19 = 1;
                                                                                                                        }
                                                                                                                        if (z17) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                i13 = (((i13 ^ 60) + ((i13 & 60) << 1)) - 58) - 1;
                                                                                                                zArr52 = zArr3;
                                                                                                                i12 = i37;
                                                                                                                zArr62 = zArr2;
                                                                                                                obj5 = obj16;
                                                                                                                obj6 = obj17;
                                                                                                                obj7 = obj18;
                                                                                                            }
                                                                                                            th = th13;
                                                                                                            obj3 = th;
                                                                                                            z12 = z19;
                                                                                                            i11 = i242;
                                                                                                            cls2 = cls;
                                                                                                            i19 = 1;
                                                                                                            i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                            while (true) {
                                                                                                                if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                }
                                                                                                                i20++;
                                                                                                                i19 = 1;
                                                                                                            }
                                                                                                            if (z17) {
                                                                                                            }
                                                                                                        }
                                                                                                        String sb5 = sb2.toString();
                                                                                                        if (!(obj5 != null)) {
                                                                                                            int i40 = $11;
                                                                                                            int i41 = (i40 ^ 111) + ((i40 & 111) << 1);
                                                                                                            int i42 = i41 % 128;
                                                                                                            $10 = i42;
                                                                                                            int i43 = i41 % 2;
                                                                                                            int i44 = i42 + 119;
                                                                                                            $11 = i44 % 128;
                                                                                                            int i45 = i44 % 2;
                                                                                                            try {
                                                                                                                Object[] objArr4 = {obj2, sb5};
                                                                                                                byte[] bArr14 = $$a;
                                                                                                                Class<?> cls10 = Class.forName($$c(bArr14[12], bArr14[21], s102));
                                                                                                                Class<?>[] clsArr = new Class[2];
                                                                                                                zArr2 = zArr62;
                                                                                                                try {
                                                                                                                    clsArr[0] = Class.forName($$c(bArr14[12], bArr14[21], s102));
                                                                                                                    clsArr[1] = cls;
                                                                                                                    obj5 = cls10.getDeclaredConstructor(clsArr).newInstance(objArr4);
                                                                                                                } catch (Throwable th15) {
                                                                                                                    th = th15;
                                                                                                                    Throwable th16 = th;
                                                                                                                    Throwable cause11 = th16.getCause();
                                                                                                                    if (cause11 == null) {
                                                                                                                        throw th16;
                                                                                                                    }
                                                                                                                    throw cause11;
                                                                                                                }
                                                                                                            } catch (Throwable th17) {
                                                                                                                th = th17;
                                                                                                            }
                                                                                                        } else {
                                                                                                            zArr2 = zArr62;
                                                                                                            if (obj6 == null) {
                                                                                                                int i46 = $10;
                                                                                                                int i47 = (i46 & 1) + (i46 | 1);
                                                                                                                $11 = i47 % 128;
                                                                                                                int i48 = i47 % 2;
                                                                                                                try {
                                                                                                                    Object[] objArr5 = {obj2, sb5};
                                                                                                                    byte[] bArr15 = $$a;
                                                                                                                    obj6 = Class.forName($$c(bArr15[12], bArr15[21], s102)).getDeclaredConstructor(Class.forName($$c(bArr15[12], bArr15[21], s102)), cls).newInstance(objArr5);
                                                                                                                } catch (Throwable th18) {
                                                                                                                    Throwable cause12 = th18.getCause();
                                                                                                                    if (cause12 == null) {
                                                                                                                        throw th18;
                                                                                                                    }
                                                                                                                    throw cause12;
                                                                                                                }
                                                                                                            } else {
                                                                                                                if (obj7 == null) {
                                                                                                                    try {
                                                                                                                        Object[] objArr6 = {obj2, sb5};
                                                                                                                        byte[] bArr16 = $$a;
                                                                                                                        obj7 = Class.forName($$c(bArr16[12], bArr16[21], s102)).getDeclaredConstructor(Class.forName($$c(bArr16[12], bArr16[21], s102)), cls).newInstance(objArr6);
                                                                                                                    } catch (Throwable th19) {
                                                                                                                        Throwable cause13 = th19.getCause();
                                                                                                                        if (cause13 == null) {
                                                                                                                            throw th19;
                                                                                                                        }
                                                                                                                        throw cause13;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    try {
                                                                                                                        Object[] objArr7 = {obj2, sb5};
                                                                                                                        byte[] bArr17 = $$a;
                                                                                                                        Object obj19 = obj5;
                                                                                                                        Object obj20 = obj6;
                                                                                                                        Object newInstance2 = Class.forName($$c(bArr17[12], bArr17[21], s102)).getDeclaredConstructor(Class.forName($$c(bArr17[12], bArr17[21], s102)), cls).newInstance(objArr7);
                                                                                                                        int i49 = $10;
                                                                                                                        int i50 = (i49 & 119) + (i49 | 119);
                                                                                                                        $11 = i50 % 128;
                                                                                                                        int i51 = i50 % 2;
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                byte b22 = bArr17[574];
                                                                                                                                byte b23 = bArr17[21];
                                                                                                                                Object obj21 = obj7;
                                                                                                                                Object newInstance3 = Class.forName($$c(b22, b23, (short) ((b23 ^ 208) | (b23 & 208)))).getDeclaredConstructor(Class.forName($$c(bArr17[12], bArr17[21], s102))).newInstance(newInstance2);
                                                                                                                                try {
                                                                                                                                    byte b24 = bArr17[574];
                                                                                                                                    byte b25 = bArr17[21];
                                                                                                                                    Class<?> cls11 = Class.forName($$c(b24, b25, (short) ((b25 ^ 208) | (b25 & 208))));
                                                                                                                                    byte b26 = bArr17[66];
                                                                                                                                    byte b27 = bArr17[342];
                                                                                                                                    cls11.getMethod($$c(b26, b27, (short) ((b27 ^ 418) | (b27 & 418))), null).invoke(newInstance3, null);
                                                                                                                                    obj4 = newInstance2;
                                                                                                                                    obj5 = obj19;
                                                                                                                                    obj6 = obj20;
                                                                                                                                    obj7 = obj21;
                                                                                                                                    zArr52 = zArr3;
                                                                                                                                    objArr32 = objArr;
                                                                                                                                    zArr62 = zArr2;
                                                                                                                                } catch (Throwable th20) {
                                                                                                                                    Throwable cause14 = th20.getCause();
                                                                                                                                    if (cause14 == null) {
                                                                                                                                        throw th20;
                                                                                                                                    }
                                                                                                                                    throw cause14;
                                                                                                                                }
                                                                                                                            } catch (Exception e10) {
                                                                                                                                StringBuilder sb6 = new StringBuilder();
                                                                                                                                byte[] bArr18 = $$a;
                                                                                                                                byte b28 = bArr18[66];
                                                                                                                                byte b29 = bArr18[176];
                                                                                                                                byte b30 = (byte) ((b29 & (-1)) + (b29 | (-1)));
                                                                                                                                sb6.append($$c(b28, b30, (short) ((b30 ^ 69) | (b30 & 69))));
                                                                                                                                sb6.append(newInstance2);
                                                                                                                                try {
                                                                                                                                    sb6.append($$c(bArr18[6], (byte) (-bArr18[335]), (short) 790));
                                                                                                                                    try {
                                                                                                                                        Object[] objArr8 = {sb6.toString(), e10};
                                                                                                                                        byte b31 = bArr18[15];
                                                                                                                                        byte b32 = bArr18[21];
                                                                                                                                        throw ((Throwable) Class.forName($$c(b31, b32, (short) ((b32 ^ 178) | (b32 & 178)))).getDeclaredConstructor(cls, Throwable.class).newInstance(objArr8));
                                                                                                                                        break;
                                                                                                                                    } catch (Throwable th21) {
                                                                                                                                        Throwable cause15 = th21.getCause();
                                                                                                                                        if (cause15 == null) {
                                                                                                                                            throw th21;
                                                                                                                                        }
                                                                                                                                        throw cause15;
                                                                                                                                    }
                                                                                                                                } catch (Throwable th22) {
                                                                                                                                    obj3 = th22;
                                                                                                                                    z12 = z19;
                                                                                                                                    i11 = i242;
                                                                                                                                    cls2 = cls;
                                                                                                                                    i19 = 1;
                                                                                                                                    i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                                    while (true) {
                                                                                                                                        if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                                        }
                                                                                                                                        i20++;
                                                                                                                                        i19 = 1;
                                                                                                                                    }
                                                                                                                                    if (z17) {
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } catch (Throwable th23) {
                                                                                                                            Throwable cause16 = th23.getCause();
                                                                                                                            if (cause16 == null) {
                                                                                                                                throw th23;
                                                                                                                            }
                                                                                                                            throw cause16;
                                                                                                                        }
                                                                                                                    } catch (Throwable th24) {
                                                                                                                        Throwable cause17 = th24.getCause();
                                                                                                                        if (cause17 == null) {
                                                                                                                            throw th24;
                                                                                                                        }
                                                                                                                        throw cause17;
                                                                                                                    }
                                                                                                                }
                                                                                                                th = th13;
                                                                                                                obj3 = th;
                                                                                                                z12 = z19;
                                                                                                                i11 = i242;
                                                                                                                cls2 = cls;
                                                                                                                i19 = 1;
                                                                                                                i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                while (true) {
                                                                                                                    if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                    }
                                                                                                                    i20++;
                                                                                                                    i19 = 1;
                                                                                                                }
                                                                                                                if (z17) {
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        obj4 = obj12;
                                                                                                        zArr52 = zArr3;
                                                                                                        objArr32 = objArr;
                                                                                                        zArr62 = zArr2;
                                                                                                    }
                                                                                                    obj8 = obj4;
                                                                                                    obj9 = obj5;
                                                                                                    objArr = objArr32;
                                                                                                    obj10 = obj6;
                                                                                                    obj11 = obj7;
                                                                                                    zArr2 = zArr62;
                                                                                                    zArr3 = zArr52;
                                                                                                }
                                                                                                bArr = new byte[7236];
                                                                                                byte[] bArr19 = $$a;
                                                                                                Object[] objArr9 = {AFc1iSDK.class.getResourceAsStream($$c(bArr19[44], (byte) (-bArr19[322]), (short) 402))};
                                                                                                short s12 = (short) 604;
                                                                                                Class<?> cls12 = Class.forName($$c(bArr19[350], bArr19[21], s12));
                                                                                                Class<?>[] clsArr2 = new Class[1];
                                                                                                i11 = i242;
                                                                                                clsArr2[0] = Class.forName($$c(bArr19[15], bArr19[21], bArr19[6]));
                                                                                                Object newInstance4 = cls12.getDeclaredConstructor(clsArr2).newInstance(objArr9);
                                                                                                Class.forName($$c(bArr19[350], bArr19[21], s12)).getMethod($$c(bArr19[106], bArr19[62], (short) 841), byte[].class).invoke(newInstance4, bArr);
                                                                                                Class<?> cls13 = Class.forName($$c(bArr19[350], bArr19[21], s12));
                                                                                                byte b33 = bArr19[66];
                                                                                                byte b34 = bArr19[342];
                                                                                                cls13.getMethod($$c(b33, b34, (short) ((b34 ^ 418) | (b34 & 418))), null).invoke(newInstance4, null);
                                                                                                i14 = 20;
                                                                                                i15 = 7196;
                                                                                                String str3 = str;
                                                                                                Class cls14 = null;
                                                                                                while (true) {
                                                                                                    int i52 = i14 + 61;
                                                                                                    try {
                                                                                                        byte b35 = bArr[((i14 | 6839) << 1) - (i14 ^ 6839)];
                                                                                                        bArr[i52] = (byte) (((b35 | (-106)) << 1) - (b35 ^ (-106)));
                                                                                                        int length2 = bArr.length;
                                                                                                        int i53 = -i14;
                                                                                                        try {
                                                                                                            Object[] objArr10 = {bArr, Integer.valueOf(i14), Integer.valueOf((length2 ^ i53) + ((length2 & i53) << 1))};
                                                                                                            bArr2 = $$a;
                                                                                                            Class<?> cls15 = Class.forName($$c((byte) ((bArr2[193] - 0) - 1), bArr2[21], (short) 903));
                                                                                                            Class<?> cls16 = Integer.TYPE;
                                                                                                            InputStream inputStream2 = (InputStream) cls15.getDeclaredConstructor(byte[].class, cls16, cls16).newInstance(objArr10);
                                                                                                            obj13 = afErrorLogForExcManagerOnly;
                                                                                                            if (!(obj13 != null)) {
                                                                                                                try {
                                                                                                                    byte[] bArr20 = new byte[16];
                                                                                                                    bArr20[0] = -32;
                                                                                                                    bArr20[1] = -37;
                                                                                                                    bArr20[2] = -13;
                                                                                                                    bArr20[3] = -3;
                                                                                                                    bArr20[4] = -67;
                                                                                                                    bArr20[5] = -64;
                                                                                                                    bArr20[6] = -35;
                                                                                                                    bArr20[7] = -70;
                                                                                                                    bArr20[8] = 12;
                                                                                                                    bArr20[9] = 65;
                                                                                                                    bArr20[10] = -107;
                                                                                                                    bArr20[11] = -111;
                                                                                                                    bArr20[12] = Byte.MAX_VALUE;
                                                                                                                    bArr20[13] = -18;
                                                                                                                    bArr20[14] = -53;
                                                                                                                    bArr20[15] = -36;
                                                                                                                    int i54 = $11;
                                                                                                                    int i55 = (i54 & 19) + (i54 | 19);
                                                                                                                    $10 = i55 % 128;
                                                                                                                    int i56 = i55 % 2;
                                                                                                                    try {
                                                                                                                        i17 = i15;
                                                                                                                        cls3 = cls14;
                                                                                                                        int i57 = (((Long) Class.forName($$c(bArr2[320], bArr2[350], (short) 548)).getMethod($$c(bArr2[12], bArr2[23], (short) 364), null).invoke(null, null)).longValue() > 0L ? 1 : (((Long) Class.forName($$c(bArr2[320], bArr2[350], (short) 548)).getMethod($$c(bArr2[12], bArr2[23], (short) 364), null).invoke(null, null)).longValue() == 0L ? 0 : -1));
                                                                                                                        int i58 = ((i57 | 3) << 1) - (i57 ^ 3);
                                                                                                                        int tapTimeout = 1312396260 - (ViewConfiguration.getTapTimeout() >> 16);
                                                                                                                        byte[] bArr21 = new byte[16];
                                                                                                                        i16 = i14;
                                                                                                                        try {
                                                                                                                            Object[] objArr11 = new Object[5];
                                                                                                                            try {
                                                                                                                                objArr11[4] = 16;
                                                                                                                                objArr11[3] = 0;
                                                                                                                                objArr11[2] = bArr21;
                                                                                                                                objArr11[1] = 0;
                                                                                                                                objArr11[0] = bArr20;
                                                                                                                                str2 = str3;
                                                                                                                                Class<?> cls17 = Class.forName($$c(bArr2[122], bArr2[21], (short) 976));
                                                                                                                                byte b36 = bArr2[106];
                                                                                                                                cls2 = cls;
                                                                                                                                try {
                                                                                                                                    byte b37 = bArr2[350];
                                                                                                                                    z12 = z19;
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            cls17.getMethod($$c(b36, b37, (short) ((b37 & 448) | (b37 ^ 448))), Object.class, cls16, Object.class, cls16, cls16).invoke(null, objArr11);
                                                                                                                                            try {
                                                                                                                                                AFj1cSDK.values(bArr21, getPurchaseType, getCurrency);
                                                                                                                                                inputStream = new AFj1iSDK(inputStream2, i58, bArr21, AFj1hSDK.AFInAppEventParameterName(tapTimeout));
                                                                                                                                            } catch (Throwable th25) {
                                                                                                                                                th2 = th25;
                                                                                                                                                obj3 = th2;
                                                                                                                                                i19 = 1;
                                                                                                                                                i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                                                while (true) {
                                                                                                                                                    if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                                                        z17 = false;
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                    if (zArr2[i20]) {
                                                                                                                                                        int i59 = $10;
                                                                                                                                                        int i60 = (i59 ^ 121) + ((i59 & 121) << i19);
                                                                                                                                                        $11 = i60 % 128;
                                                                                                                                                        int i61 = i60 % 2;
                                                                                                                                                        z17 = true;
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                    i20++;
                                                                                                                                                    i19 = 1;
                                                                                                                                                }
                                                                                                                                                if (z17) {
                                                                                                                                                    afErrorLogForExcManagerOnly = null;
                                                                                                                                                    getLevel = null;
                                                                                                                                                    i10 = 0;
                                                                                                                                                    z10 = z11;
                                                                                                                                                    int i62 = (i11 - 102) - 1;
                                                                                                                                                    i242 = ((i62 & 104) << 1) + (i62 ^ 104);
                                                                                                                                                    i23 = 1;
                                                                                                                                                    i22 = i10;
                                                                                                                                                    zArr42 = zArr;
                                                                                                                                                    $$c = str;
                                                                                                                                                    zArr52 = zArr3;
                                                                                                                                                    objArr32 = objArr;
                                                                                                                                                    zArr62 = zArr2;
                                                                                                                                                    cls = cls2;
                                                                                                                                                    z19 = z12;
                                                                                                                                                } else {
                                                                                                                                                    byte[] bArr22 = $$a;
                                                                                                                                                    byte b38 = bArr22[350];
                                                                                                                                                    byte b39 = bArr22[176];
                                                                                                                                                    try {
                                                                                                                                                        Object[] objArr12 = {$$c(b38, (byte) ((b39 ^ (-1)) + ((b39 & (-1)) << 1)), (short) 713), obj3};
                                                                                                                                                        byte b40 = bArr22[15];
                                                                                                                                                        byte b41 = bArr22[21];
                                                                                                                                                        throw ((Throwable) Class.forName($$c(b40, b41, (short) ((b41 ^ 178) | (b41 & 178)))).getDeclaredConstructor(cls2, Throwable.class).newInstance(objArr12));
                                                                                                                                                    } catch (Throwable th26) {
                                                                                                                                                        Throwable cause18 = th26.getCause();
                                                                                                                                                        if (cause18 == null) {
                                                                                                                                                            throw th26;
                                                                                                                                                        }
                                                                                                                                                        throw cause18;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th27) {
                                                                                                                                            th = th27;
                                                                                                                                            Throwable th28 = th;
                                                                                                                                            cause4 = th28.getCause();
                                                                                                                                            if (cause4 != null) {
                                                                                                                                                throw th28;
                                                                                                                                            }
                                                                                                                                            throw cause4;
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th29) {
                                                                                                                                        th = th29;
                                                                                                                                        Throwable th282 = th;
                                                                                                                                        cause4 = th282.getCause();
                                                                                                                                        if (cause4 != null) {
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } catch (Throwable th30) {
                                                                                                                                    th = th30;
                                                                                                                                }
                                                                                                                            } catch (Throwable th31) {
                                                                                                                                th = th31;
                                                                                                                            }
                                                                                                                        } catch (Throwable th32) {
                                                                                                                            th = th32;
                                                                                                                        }
                                                                                                                    } catch (Throwable th33) {
                                                                                                                        Throwable cause19 = th33.getCause();
                                                                                                                        if (cause19 == null) {
                                                                                                                            throw th33;
                                                                                                                        }
                                                                                                                        throw cause19;
                                                                                                                    }
                                                                                                                } catch (Throwable th34) {
                                                                                                                    th2 = th34;
                                                                                                                    z12 = z19;
                                                                                                                    cls2 = cls;
                                                                                                                    obj3 = th2;
                                                                                                                    i19 = 1;
                                                                                                                    i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                    while (true) {
                                                                                                                        if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                        }
                                                                                                                        i20++;
                                                                                                                        i19 = 1;
                                                                                                                    }
                                                                                                                    if (z17) {
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                i16 = i14;
                                                                                                                i17 = i15;
                                                                                                                cls3 = cls14;
                                                                                                                str2 = str3;
                                                                                                                z12 = z19;
                                                                                                                cls2 = cls;
                                                                                                                try {
                                                                                                                    objArr2 = new Object[]{0, Float.valueOf(0.0f), Float.valueOf(0.0f)};
                                                                                                                    byte b42 = bArr2[350];
                                                                                                                    cls4 = Class.forName($$c(b42, b42, (short) 115));
                                                                                                                } catch (Throwable th35) {
                                                                                                                    th = th35;
                                                                                                                }
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        String $$c4 = $$c((byte) (-bArr2[107]), bArr2[342], (short) ($$b & 919));
                                                                                                                        Class<?> cls18 = Float.TYPE;
                                                                                                                        int i63 = -(((Float) cls4.getMethod($$c4, cls16, cls18, cls18).invoke(null, objArr2)).floatValue() > 0.0f ? 1 : (((Float) cls4.getMethod($$c4, cls16, cls18, cls18).invoke(null, objArr2)).floatValue() == 0.0f ? 0 : -1));
                                                                                                                        int i64 = (i63 ^ (-1879125294)) + ((i63 & (-1879125294)) << 1);
                                                                                                                        try {
                                                                                                                            Object[] objArr13 = {0, 0};
                                                                                                                            try {
                                                                                                                                Class<?> cls19 = Class.forName($$c((byte) (-bArr2[107]), bArr2[350], (short) 833));
                                                                                                                                byte b43 = bArr2[21];
                                                                                                                                try {
                                                                                                                                    byte b44 = (byte) (-bArr2[107]);
                                                                                                                                    try {
                                                                                                                                        Object[] objArr14 = {inputStream2, Integer.valueOf(i64), null, Integer.valueOf(1 - ((Integer) cls19.getMethod($$c(b43, b44, (short) ((b44 ^ 256) | (b44 & 256))), cls16, cls16).invoke(null, objArr13)).intValue())};
                                                                                                                                        byte b45 = bArr2[307];
                                                                                                                                        try {
                                                                                                                                            byte b46 = bArr2[342];
                                                                                                                                            Class<?> cls20 = Class.forName($$c(b45, b46, (short) ((b46 ^ 323) | (b46 & 323))), true, (ClassLoader) getLevel);
                                                                                                                                            try {
                                                                                                                                                String $$c5 = $$c((byte) (-bArr2[107]), (byte) (-bArr2[4]), (short) 496);
                                                                                                                                                Class<?>[] clsArr3 = new Class[4];
                                                                                                                                                try {
                                                                                                                                                    clsArr3[0] = Class.forName($$c(bArr2[15], bArr2[21], bArr2[6]));
                                                                                                                                                    clsArr3[1] = cls16;
                                                                                                                                                    clsArr3[2] = byte[].class;
                                                                                                                                                    clsArr3[3] = cls16;
                                                                                                                                                    inputStream = (InputStream) cls20.getMethod($$c5, clsArr3).invoke(obj13, objArr14);
                                                                                                                                                } catch (Throwable th36) {
                                                                                                                                                    th = th36;
                                                                                                                                                    Throwable th37 = th;
                                                                                                                                                    cause3 = th37.getCause();
                                                                                                                                                    if (cause3 == null) {
                                                                                                                                                        throw th37;
                                                                                                                                                    }
                                                                                                                                                    throw cause3;
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th38) {
                                                                                                                                                th = th38;
                                                                                                                                                Throwable th372 = th;
                                                                                                                                                cause3 = th372.getCause();
                                                                                                                                                if (cause3 == null) {
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th39) {
                                                                                                                                            th = th39;
                                                                                                                                            Throwable th3722 = th;
                                                                                                                                            cause3 = th3722.getCause();
                                                                                                                                            if (cause3 == null) {
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th40) {
                                                                                                                                        th = th40;
                                                                                                                                    }
                                                                                                                                } catch (Throwable th41) {
                                                                                                                                    th = th41;
                                                                                                                                    Throwable th42 = th;
                                                                                                                                    Throwable cause20 = th42.getCause();
                                                                                                                                    if (cause20 == null) {
                                                                                                                                        throw th42;
                                                                                                                                    }
                                                                                                                                    throw cause20;
                                                                                                                                }
                                                                                                                            } catch (Throwable th43) {
                                                                                                                                th = th43;
                                                                                                                            }
                                                                                                                        } catch (Throwable th44) {
                                                                                                                            th = th44;
                                                                                                                        }
                                                                                                                    } catch (Throwable th45) {
                                                                                                                        th = th45;
                                                                                                                        Throwable th46 = th;
                                                                                                                        cause2 = th46.getCause();
                                                                                                                        if (cause2 != null) {
                                                                                                                            throw th46;
                                                                                                                        }
                                                                                                                        throw cause2;
                                                                                                                    }
                                                                                                                } catch (Throwable th47) {
                                                                                                                    th = th47;
                                                                                                                    Throwable th462 = th;
                                                                                                                    cause2 = th462.getCause();
                                                                                                                    if (cause2 != null) {
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            try {
                                                                                                                Object[] objArr15 = {Long.valueOf(16)};
                                                                                                                try {
                                                                                                                    Class<?> cls21 = Class.forName($$c(bArr2[15], bArr2[21], bArr2[6]));
                                                                                                                    byte b47 = bArr2[92];
                                                                                                                    byte b48 = bArr2[66];
                                                                                                                    ((Long) cls21.getMethod($$c(b47, b48, (short) ((b48 ^ 523) | (b48 & 523))), Long.TYPE).invoke(inputStream, objArr15)).longValue();
                                                                                                                    if (!z13) {
                                                                                                                        Object obj22 = afErrorLogForExcManagerOnly;
                                                                                                                        Object obj23 = obj22 == null ? obj9 : obj10;
                                                                                                                        Object obj24 = (obj22 == null ? 'F' : (char) 27) != 27 ? obj11 : obj8;
                                                                                                                        int i65 = $11 + 11;
                                                                                                                        $10 = i65 % 128;
                                                                                                                        int i66 = i65 % 2;
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                byte b49 = bArr2[574];
                                                                                                                                byte b50 = bArr2[21];
                                                                                                                                Object newInstance5 = Class.forName($$c(b49, b50, (short) (b50 | 208))).getDeclaredConstructor(Class.forName($$c(bArr2[12], bArr2[21], s102))).newInstance(obj23);
                                                                                                                                if (z12) {
                                                                                                                                    try {
                                                                                                                                        Class<?> cls22 = Class.forName($$c(bArr2[12], bArr2[21], s102));
                                                                                                                                        byte b51 = bArr2[117];
                                                                                                                                        byte b52 = bArr2[66];
                                                                                                                                        ((Boolean) cls22.getMethod($$c(b51, b52, (short) ((b52 ^ 610) | (b52 & 610))), null).invoke(obj23, null)).booleanValue();
                                                                                                                                    } catch (Throwable th48) {
                                                                                                                                        Throwable cause21 = th48.getCause();
                                                                                                                                        if (cause21 == null) {
                                                                                                                                            throw th48;
                                                                                                                                        }
                                                                                                                                        throw cause21;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                int i67 = 1024;
                                                                                                                                try {
                                                                                                                                    byte[] bArr23 = new byte[1024];
                                                                                                                                    int i68 = i17;
                                                                                                                                    while (i68 > 0) {
                                                                                                                                        try {
                                                                                                                                            Object[] objArr16 = {bArr23, 0, Integer.valueOf(Math.min(i67, i68))};
                                                                                                                                            byte[] bArr24 = $$a;
                                                                                                                                            Class<?> cls23 = Class.forName($$c(bArr24[15], bArr24[21], bArr24[6]));
                                                                                                                                            String $$c6 = $$c(bArr24[92], bArr24[62], (short) 793);
                                                                                                                                            Class<?> cls24 = Integer.TYPE;
                                                                                                                                            int intValue = ((Integer) cls23.getMethod($$c6, byte[].class, cls24, cls24).invoke(inputStream, objArr16)).intValue();
                                                                                                                                            if (intValue == -1) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                Object[] objArr17 = {bArr23, 0, Integer.valueOf(intValue)};
                                                                                                                                                byte b53 = bArr24[574];
                                                                                                                                                byte[] bArr25 = bArr23;
                                                                                                                                                byte b54 = bArr24[21];
                                                                                                                                                boolean z20 = z13;
                                                                                                                                                Class<?> cls25 = Class.forName($$c(b53, b54, (short) ((b54 & 208) | (b54 ^ 208))));
                                                                                                                                                byte b55 = bArr24[66];
                                                                                                                                                byte b56 = bArr24[6];
                                                                                                                                                cls25.getMethod($$c(b55, b56, (short) ((b56 ^ 807) | (b56 & 807))), byte[].class, cls24, cls24).invoke(newInstance5, objArr17);
                                                                                                                                                i68 = (i68 - (~(-intValue))) - 1;
                                                                                                                                                bArr23 = bArr25;
                                                                                                                                                z13 = z20;
                                                                                                                                                i67 = 1024;
                                                                                                                                            } catch (Throwable th49) {
                                                                                                                                                Throwable cause22 = th49.getCause();
                                                                                                                                                if (cause22 == null) {
                                                                                                                                                    throw th49;
                                                                                                                                                }
                                                                                                                                                throw cause22;
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th50) {
                                                                                                                                            Throwable cause23 = th50.getCause();
                                                                                                                                            if (cause23 == null) {
                                                                                                                                                throw th50;
                                                                                                                                            }
                                                                                                                                            throw cause23;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    z15 = z13;
                                                                                                                                    int i69 = $10 + 57;
                                                                                                                                    $11 = i69 % 128;
                                                                                                                                    int i70 = i69 % 2;
                                                                                                                                    try {
                                                                                                                                        byte[] bArr26 = $$a;
                                                                                                                                        byte b57 = bArr26[574];
                                                                                                                                        byte b58 = bArr26[21];
                                                                                                                                        Object invoke4 = Class.forName($$c(b57, b58, (short) (b58 | 208))).getMethod($$c(bArr26[66], (byte) (-bArr26[107]), (short) 480), null).invoke(newInstance5, null);
                                                                                                                                        try {
                                                                                                                                            Class<?> cls26 = Class.forName($$c(bArr26[320], bArr26[21], bArr26[324]));
                                                                                                                                            byte b59 = bArr26[92];
                                                                                                                                            byte b60 = bArr26[66];
                                                                                                                                            cls26.getMethod($$c(b59, b60, (short) ((b60 ^ 712) | (b60 & 712))), null).invoke(invoke4, null);
                                                                                                                                            try {
                                                                                                                                                byte b61 = bArr26[574];
                                                                                                                                                byte b62 = bArr26[21];
                                                                                                                                                Class<?> cls27 = Class.forName($$c(b61, b62, (short) ((b62 ^ 208) | (b62 & 208))));
                                                                                                                                                byte b63 = bArr26[66];
                                                                                                                                                byte b64 = bArr26[342];
                                                                                                                                                cls27.getMethod($$c(b63, b64, (short) ((b64 ^ 418) | (b64 & 418))), null).invoke(newInstance5, null);
                                                                                                                                                Method declaredMethod2 = Class.forName($$c(bArr26[342], bArr26[31], (short) 790)).getDeclaredMethod($$c(bArr26[119], bArr26[12], (short) 582), cls2, cls2, Integer.TYPE);
                                                                                                                                                Object[] objArr18 = new Object[3];
                                                                                                                                                try {
                                                                                                                                                    Class<?> cls28 = Class.forName($$c(bArr26[12], bArr26[21], s102));
                                                                                                                                                    byte b65 = bArr26[775];
                                                                                                                                                    byte b66 = (byte) (-bArr26[107]);
                                                                                                                                                    objArr18[0] = cls28.getMethod($$c(b65, b66, (short) ((b66 ^ 295) | (b66 & 295))), null).invoke(obj23, null);
                                                                                                                                                    try {
                                                                                                                                                        Class<?> cls29 = Class.forName($$c(bArr26[12], bArr26[21], s102));
                                                                                                                                                        byte b67 = bArr26[775];
                                                                                                                                                        byte b68 = (byte) (-bArr26[107]);
                                                                                                                                                        objArr18[1] = cls29.getMethod($$c(b67, b68, (short) ((b68 ^ 295) | (b68 & 295))), null).invoke(obj24, null);
                                                                                                                                                        objArr18[2] = 0;
                                                                                                                                                        newInstance = declaredMethod2.invoke(null, objArr18);
                                                                                                                                                        int i71 = $10;
                                                                                                                                                        int i72 = ((i71 | 23) << 1) - (i71 ^ 23);
                                                                                                                                                        $11 = i72 % 128;
                                                                                                                                                        int i73 = i72 % 2;
                                                                                                                                                        try {
                                                                                                                                                            Class<?> cls30 = Class.forName($$c(bArr26[12], bArr26[21], s102));
                                                                                                                                                            byte b69 = bArr26[62];
                                                                                                                                                            byte b70 = bArr26[31];
                                                                                                                                                            short s13 = (short) HttpStatus.HTTP_NOT_IMPLEMENTED;
                                                                                                                                                            ((Boolean) cls30.getMethod($$c(b69, b70, s13), null).invoke(obj23, null)).booleanValue();
                                                                                                                                                            try {
                                                                                                                                                                ((Boolean) Class.forName($$c(bArr26[12], bArr26[21], s102)).getMethod($$c(bArr26[62], bArr26[31], s13), null).invoke(obj24, null)).booleanValue();
                                                                                                                                                                if (getLevel == null) {
                                                                                                                                                                    int i74 = $10 + 91;
                                                                                                                                                                    $11 = i74 % 128;
                                                                                                                                                                    int i75 = i74 % 2;
                                                                                                                                                                    try {
                                                                                                                                                                        getLevel = Class.class.getMethod($$c(bArr26[21], (byte) (-bArr26[107]), (short) 524), null).invoke(AFc1iSDK.class, null);
                                                                                                                                                                    } catch (Throwable th51) {
                                                                                                                                                                        Throwable cause24 = th51.getCause();
                                                                                                                                                                        if (cause24 == null) {
                                                                                                                                                                            throw th51;
                                                                                                                                                                        }
                                                                                                                                                                        throw cause24;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            } catch (Throwable th52) {
                                                                                                                                                                Throwable cause25 = th52.getCause();
                                                                                                                                                                if (cause25 == null) {
                                                                                                                                                                    throw th52;
                                                                                                                                                                }
                                                                                                                                                                throw cause25;
                                                                                                                                                            }
                                                                                                                                                        } catch (Throwable th53) {
                                                                                                                                                            Throwable cause26 = th53.getCause();
                                                                                                                                                            if (cause26 == null) {
                                                                                                                                                                throw th53;
                                                                                                                                                            }
                                                                                                                                                            throw cause26;
                                                                                                                                                        }
                                                                                                                                                    } catch (Throwable th54) {
                                                                                                                                                        Throwable cause27 = th54.getCause();
                                                                                                                                                        if (cause27 == null) {
                                                                                                                                                            throw th54;
                                                                                                                                                        }
                                                                                                                                                        throw cause27;
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable th55) {
                                                                                                                                                    Throwable cause28 = th55.getCause();
                                                                                                                                                    if (cause28 == null) {
                                                                                                                                                        throw th55;
                                                                                                                                                    }
                                                                                                                                                    throw cause28;
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th56) {
                                                                                                                                                Throwable cause29 = th56.getCause();
                                                                                                                                                if (cause29 == null) {
                                                                                                                                                    throw th56;
                                                                                                                                                }
                                                                                                                                                throw cause29;
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th57) {
                                                                                                                                            Throwable cause30 = th57.getCause();
                                                                                                                                            if (cause30 == null) {
                                                                                                                                                throw th57;
                                                                                                                                            }
                                                                                                                                            throw cause30;
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th58) {
                                                                                                                                        Throwable cause31 = th58.getCause();
                                                                                                                                        if (cause31 == null) {
                                                                                                                                            throw th58;
                                                                                                                                        }
                                                                                                                                        throw cause31;
                                                                                                                                    }
                                                                                                                                } catch (Throwable th59) {
                                                                                                                                    try {
                                                                                                                                        byte[] bArr27 = $$a;
                                                                                                                                        Class<?> cls31 = Class.forName($$c(bArr27[12], bArr27[21], s102));
                                                                                                                                        byte b71 = bArr27[62];
                                                                                                                                        byte b72 = bArr27[31];
                                                                                                                                        short s14 = (short) HttpStatus.HTTP_NOT_IMPLEMENTED;
                                                                                                                                        ((Boolean) cls31.getMethod($$c(b71, b72, s14), null).invoke(obj23, null)).booleanValue();
                                                                                                                                        int i76 = $10 + 105;
                                                                                                                                        $11 = i76 % 128;
                                                                                                                                        int i77 = i76 % 2;
                                                                                                                                        try {
                                                                                                                                            ((Boolean) Class.forName($$c(bArr27[12], bArr27[21], s102)).getMethod($$c(bArr27[62], bArr27[31], s14), null).invoke(obj24, null)).booleanValue();
                                                                                                                                            throw th59;
                                                                                                                                        } catch (Throwable th60) {
                                                                                                                                            Throwable cause32 = th60.getCause();
                                                                                                                                            if (cause32 == null) {
                                                                                                                                                throw th60;
                                                                                                                                            }
                                                                                                                                            throw cause32;
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th61) {
                                                                                                                                        Throwable cause33 = th61.getCause();
                                                                                                                                        if (cause33 == null) {
                                                                                                                                            throw th61;
                                                                                                                                        }
                                                                                                                                        throw cause33;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } catch (Throwable th62) {
                                                                                                                                Throwable cause34 = th62.getCause();
                                                                                                                                if (cause34 == null) {
                                                                                                                                    throw th62;
                                                                                                                                }
                                                                                                                                throw cause34;
                                                                                                                            }
                                                                                                                        } catch (Exception e11) {
                                                                                                                            StringBuilder sb7 = new StringBuilder();
                                                                                                                            byte[] bArr28 = $$a;
                                                                                                                            byte b73 = bArr28[66];
                                                                                                                            byte b74 = bArr28[176];
                                                                                                                            sb7.append($$c(b73, (byte) ((b74 ^ (-1)) + ((b74 & (-1)) << 1)), (short) 687));
                                                                                                                            sb7.append(obj23);
                                                                                                                            sb7.append($$c(bArr28[6], (byte) (-bArr28[335]), (short) 790));
                                                                                                                            try {
                                                                                                                                Object[] objArr19 = {sb7.toString(), e11};
                                                                                                                                byte b75 = bArr28[15];
                                                                                                                                byte b76 = bArr28[21];
                                                                                                                                throw ((Throwable) Class.forName($$c(b75, b76, (short) ((b76 ^ 178) | (b76 & 178)))).getDeclaredConstructor(cls2, Throwable.class).newInstance(objArr19));
                                                                                                                                break;
                                                                                                                            } catch (Throwable th63) {
                                                                                                                                Throwable cause35 = th63.getCause();
                                                                                                                                if (cause35 == null) {
                                                                                                                                    throw th63;
                                                                                                                                }
                                                                                                                                throw cause35;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        z15 = z13;
                                                                                                                        try {
                                                                                                                            ZipInputStream zipInputStream = new ZipInputStream(inputStream);
                                                                                                                            ZipEntry nextEntry = zipInputStream.getNextEntry();
                                                                                                                            int i78 = $10;
                                                                                                                            int i79 = (i78 & 89) + (i78 | 89);
                                                                                                                            $11 = i79 % 128;
                                                                                                                            int i80 = i79 % 2;
                                                                                                                            try {
                                                                                                                                Object[] objArr20 = {zipInputStream};
                                                                                                                                byte b77 = bArr2[861];
                                                                                                                                byte b78 = bArr2[21];
                                                                                                                                short s15 = (short) CloseCodes.PROTOCOL_ERROR;
                                                                                                                                Class<?> cls32 = Class.forName($$c(b77, b78, s15));
                                                                                                                                Class<?>[] clsArr4 = new Class[1];
                                                                                                                                try {
                                                                                                                                    clsArr4[0] = Class.forName($$c(bArr2[15], bArr2[21], bArr2[6]));
                                                                                                                                    Object newInstance6 = cls32.getDeclaredConstructor(clsArr4).newInstance(objArr20);
                                                                                                                                    try {
                                                                                                                                        short s16 = (short) 576;
                                                                                                                                        Object newInstance7 = Class.forName($$c(bArr2[193], bArr2[21], s16)).getDeclaredConstructor(null).newInstance(null);
                                                                                                                                        byte[] bArr29 = new byte[1024];
                                                                                                                                        int i81 = 0;
                                                                                                                                        while (true) {
                                                                                                                                            try {
                                                                                                                                                bArr3 = $$a;
                                                                                                                                                int intValue2 = ((Integer) Class.forName($$c(bArr3[861], bArr3[21], s15)).getMethod($$c(bArr3[92], bArr3[62], (short) 793), byte[].class).invoke(newInstance6, bArr29)).intValue();
                                                                                                                                                if (!(intValue2 <= 0)) {
                                                                                                                                                    if ((((long) i81) < nextEntry.getSize() ? (char) 16 : '=') == '=') {
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        Object[] objArr21 = new Object[3];
                                                                                                                                                        try {
                                                                                                                                                            objArr21[2] = Integer.valueOf(intValue2);
                                                                                                                                                            objArr21[1] = 0;
                                                                                                                                                            objArr21[0] = bArr29;
                                                                                                                                                            Class<?> cls33 = Class.forName($$c(bArr3[193], bArr3[21], s16));
                                                                                                                                                            byte b79 = bArr3[66];
                                                                                                                                                            byte b80 = bArr3[6];
                                                                                                                                                            ZipEntry zipEntry = nextEntry;
                                                                                                                                                            String $$c7 = $$c(b79, b80, (short) ((b80 & 807) | (b80 ^ 807)));
                                                                                                                                                            try {
                                                                                                                                                                Class<?> cls34 = Integer.TYPE;
                                                                                                                                                                cls33.getMethod($$c7, byte[].class, cls34, cls34).invoke(newInstance7, objArr21);
                                                                                                                                                                i81 += intValue2;
                                                                                                                                                                nextEntry = zipEntry;
                                                                                                                                                            } catch (Throwable th64) {
                                                                                                                                                                th = th64;
                                                                                                                                                                Throwable th65 = th;
                                                                                                                                                                Throwable cause36 = th65.getCause();
                                                                                                                                                                if (cause36 == null) {
                                                                                                                                                                    throw th65;
                                                                                                                                                                }
                                                                                                                                                                throw cause36;
                                                                                                                                                            }
                                                                                                                                                        } catch (Throwable th66) {
                                                                                                                                                            th = th66;
                                                                                                                                                        }
                                                                                                                                                    } catch (Throwable th67) {
                                                                                                                                                        th = th67;
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th68) {
                                                                                                                                                Throwable cause37 = th68.getCause();
                                                                                                                                                if (cause37 == null) {
                                                                                                                                                    throw th68;
                                                                                                                                                }
                                                                                                                                                throw cause37;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            Object invoke5 = Class.forName($$c(bArr3[193], bArr3[21], s16)).getMethod($$c(bArr3[117], bArr3[92], (short) (-bArr3[2])), null).invoke(newInstance7, null);
                                                                                                                                            try {
                                                                                                                                                Class<?> cls35 = Class.forName($$c(bArr3[861], bArr3[21], s15));
                                                                                                                                                byte b81 = bArr3[66];
                                                                                                                                                byte b82 = bArr3[342];
                                                                                                                                                cls35.getMethod($$c(b81, b82, (short) (b82 | 418)), null).invoke(newInstance6, null);
                                                                                                                                                int i82 = $10 + 7;
                                                                                                                                                $11 = i82 % 128;
                                                                                                                                                int i83 = i82 % 2;
                                                                                                                                                try {
                                                                                                                                                    byte[] bArr30 = $$a;
                                                                                                                                                    Class<?> cls36 = Class.forName($$c(bArr30[193], bArr30[21], s16));
                                                                                                                                                    byte b83 = bArr30[66];
                                                                                                                                                    byte b84 = bArr30[342];
                                                                                                                                                    cls36.getMethod($$c(b83, b84, (short) (b84 | 418)), null).invoke(newInstance7, null);
                                                                                                                                                    int i84 = $10;
                                                                                                                                                    int i85 = (i84 & 47) + (i84 | 47);
                                                                                                                                                    $11 = i85 % 128;
                                                                                                                                                    int i86 = i85 % 2;
                                                                                                                                                    try {
                                                                                                                                                        byte[] bArr31 = $$a;
                                                                                                                                                        try {
                                                                                                                                                            Object invoke6 = Class.class.getMethod($$c(bArr31[21], (byte) (-bArr31[107]), (short) 524), null).invoke(AFc1iSDK.class, null);
                                                                                                                                                            Class<?> cls37 = Class.forName($$c(bArr31[1], bArr31[31], (short) 876));
                                                                                                                                                            Class<?>[] clsArr5 = new Class[2];
                                                                                                                                                            short s17 = (short) 944;
                                                                                                                                                            clsArr5[0] = Class.forName($$c(bArr31[15], bArr31[21], s17));
                                                                                                                                                            try {
                                                                                                                                                                byte b85 = bArr31[342];
                                                                                                                                                                byte b86 = bArr31[21];
                                                                                                                                                                clsArr5[1] = Class.forName($$c(b85, b86, (short) (b86 | 642)));
                                                                                                                                                                Constructor<?> declaredConstructor = cls37.getDeclaredConstructor(clsArr5);
                                                                                                                                                                Object[] objArr22 = new Object[2];
                                                                                                                                                                try {
                                                                                                                                                                    try {
                                                                                                                                                                        objArr22[0] = Class.forName($$c(bArr31[15], bArr31[21], s17)).getMethod($$c(bArr31[92], bArr31[6], bArr31[861]), byte[].class).invoke(null, invoke5);
                                                                                                                                                                        objArr22[1] = invoke6;
                                                                                                                                                                        newInstance = declaredConstructor.newInstance(objArr22);
                                                                                                                                                                    } catch (Throwable th69) {
                                                                                                                                                                        th = th69;
                                                                                                                                                                        Throwable th70 = th;
                                                                                                                                                                        Throwable cause38 = th70.getCause();
                                                                                                                                                                        if (cause38 == null) {
                                                                                                                                                                            throw th70;
                                                                                                                                                                        }
                                                                                                                                                                        throw cause38;
                                                                                                                                                                    }
                                                                                                                                                                } catch (Throwable th71) {
                                                                                                                                                                    th = th71;
                                                                                                                                                                }
                                                                                                                                                            } catch (Throwable th72) {
                                                                                                                                                                th = th72;
                                                                                                                                                                obj3 = th;
                                                                                                                                                                i19 = 1;
                                                                                                                                                                i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                                                                while (true) {
                                                                                                                                                                    if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                                                                    }
                                                                                                                                                                    i20++;
                                                                                                                                                                    i19 = 1;
                                                                                                                                                                }
                                                                                                                                                                if (z17) {
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    Class<?> cls38 = Class.forName($$c(bArr31[49], bArr31[31], (short) 761));
                                                                                                                                                                    byte b87 = bArr31[29];
                                                                                                                                                                    Field declaredField = cls38.getDeclaredField($$c(b87, b87, (short) ($$b & 957)));
                                                                                                                                                                    declaredField.setAccessible(true);
                                                                                                                                                                    Object obj25 = declaredField.get(invoke6);
                                                                                                                                                                    Class<?> cls39 = obj25.getClass();
                                                                                                                                                                    byte b88 = bArr31[574];
                                                                                                                                                                    Field declaredField2 = cls39.getDeclaredField($$c(b88, bArr31[60], b88));
                                                                                                                                                                    declaredField2.setAccessible(true);
                                                                                                                                                                    Field declaredField3 = cls39.getDeclaredField($$c((byte) (-bArr31[254]), bArr31[60], (short) 462));
                                                                                                                                                                    declaredField3.setAccessible(true);
                                                                                                                                                                    Object obj26 = declaredField2.get(obj25);
                                                                                                                                                                    Object obj27 = declaredField3.get(obj25);
                                                                                                                                                                    Object obj28 = declaredField.get(newInstance);
                                                                                                                                                                    ArrayList arrayList = new ArrayList((List) obj26);
                                                                                                                                                                    Class<?> componentType = obj27.getClass().getComponentType();
                                                                                                                                                                    length = Array.getLength(obj27);
                                                                                                                                                                    Object newInstance8 = Array.newInstance(componentType, length);
                                                                                                                                                                    i18 = 0;
                                                                                                                                                                    while (true) {
                                                                                                                                                                        if ((i18 < length ? (char) 23 : '\n') != 23) {
                                                                                                                                                                        }
                                                                                                                                                                        i18 = (((i18 + 72) - 1) - 69) - 1;
                                                                                                                                                                        cls3 = cls5;
                                                                                                                                                                    }
                                                                                                                                                                    declaredField2.set(obj28, arrayList);
                                                                                                                                                                    declaredField3.set(obj28, newInstance8);
                                                                                                                                                                    if (getLevel == null) {
                                                                                                                                                                    }
                                                                                                                                                                } catch (Exception e12) {
                                                                                                                                                                    e = e12;
                                                                                                                                                                }
                                                                                                                                                            } catch (Throwable th73) {
                                                                                                                                                                th = th73;
                                                                                                                                                                obj3 = th;
                                                                                                                                                                i19 = 1;
                                                                                                                                                                i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                                                                while (true) {
                                                                                                                                                                    if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                                                                    }
                                                                                                                                                                    i20++;
                                                                                                                                                                    i19 = 1;
                                                                                                                                                                }
                                                                                                                                                                if (z17) {
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        } catch (Throwable th74) {
                                                                                                                                                            th = th74;
                                                                                                                                                            Throwable th75 = th;
                                                                                                                                                            Throwable cause39 = th75.getCause();
                                                                                                                                                            if (cause39 == null) {
                                                                                                                                                                throw th75;
                                                                                                                                                            }
                                                                                                                                                            throw cause39;
                                                                                                                                                        }
                                                                                                                                                    } catch (Throwable th76) {
                                                                                                                                                        th = th76;
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable th77) {
                                                                                                                                                    try {
                                                                                                                                                        Throwable cause40 = th77.getCause();
                                                                                                                                                        if (cause40 == null) {
                                                                                                                                                            throw th77;
                                                                                                                                                        }
                                                                                                                                                        throw cause40;
                                                                                                                                                    } catch (IOException unused6) {
                                                                                                                                                        int i842 = $10;
                                                                                                                                                        int i852 = (i842 & 47) + (i842 | 47);
                                                                                                                                                        $11 = i852 % 128;
                                                                                                                                                        int i862 = i852 % 2;
                                                                                                                                                        byte[] bArr312 = $$a;
                                                                                                                                                        Object invoke62 = Class.class.getMethod($$c(bArr312[21], (byte) (-bArr312[107]), (short) 524), null).invoke(AFc1iSDK.class, null);
                                                                                                                                                        Class<?> cls372 = Class.forName($$c(bArr312[1], bArr312[31], (short) 876));
                                                                                                                                                        Class<?>[] clsArr52 = new Class[2];
                                                                                                                                                        short s172 = (short) 944;
                                                                                                                                                        clsArr52[0] = Class.forName($$c(bArr312[15], bArr312[21], s172));
                                                                                                                                                        byte b852 = bArr312[342];
                                                                                                                                                        byte b862 = bArr312[21];
                                                                                                                                                        clsArr52[1] = Class.forName($$c(b852, b862, (short) (b862 | 642)));
                                                                                                                                                        Constructor<?> declaredConstructor2 = cls372.getDeclaredConstructor(clsArr52);
                                                                                                                                                        Object[] objArr222 = new Object[2];
                                                                                                                                                        objArr222[0] = Class.forName($$c(bArr312[15], bArr312[21], s172)).getMethod($$c(bArr312[92], bArr312[6], bArr312[861]), byte[].class).invoke(null, invoke5);
                                                                                                                                                        objArr222[1] = invoke62;
                                                                                                                                                        newInstance = declaredConstructor2.newInstance(objArr222);
                                                                                                                                                        Class<?> cls382 = Class.forName($$c(bArr312[49], bArr312[31], (short) 761));
                                                                                                                                                        byte b872 = bArr312[29];
                                                                                                                                                        Field declaredField4 = cls382.getDeclaredField($$c(b872, b872, (short) ($$b & 957)));
                                                                                                                                                        declaredField4.setAccessible(true);
                                                                                                                                                        Object obj252 = declaredField4.get(invoke62);
                                                                                                                                                        Class<?> cls392 = obj252.getClass();
                                                                                                                                                        byte b882 = bArr312[574];
                                                                                                                                                        Field declaredField22 = cls392.getDeclaredField($$c(b882, bArr312[60], b882));
                                                                                                                                                        declaredField22.setAccessible(true);
                                                                                                                                                        Field declaredField32 = cls392.getDeclaredField($$c((byte) (-bArr312[254]), bArr312[60], (short) 462));
                                                                                                                                                        declaredField32.setAccessible(true);
                                                                                                                                                        Object obj262 = declaredField22.get(obj252);
                                                                                                                                                        Object obj272 = declaredField32.get(obj252);
                                                                                                                                                        Object obj282 = declaredField4.get(newInstance);
                                                                                                                                                        ArrayList arrayList2 = new ArrayList((List) obj262);
                                                                                                                                                        Class<?> componentType2 = obj272.getClass().getComponentType();
                                                                                                                                                        length = Array.getLength(obj272);
                                                                                                                                                        Object newInstance82 = Array.newInstance(componentType2, length);
                                                                                                                                                        i18 = 0;
                                                                                                                                                        while (true) {
                                                                                                                                                            if ((i18 < length ? (char) 23 : '\n') != 23) {
                                                                                                                                                            }
                                                                                                                                                            i18 = (((i18 + 72) - 1) - 69) - 1;
                                                                                                                                                            cls3 = cls5;
                                                                                                                                                        }
                                                                                                                                                        declaredField22.set(obj282, arrayList2);
                                                                                                                                                        declaredField32.set(obj282, newInstance82);
                                                                                                                                                        if (getLevel == null) {
                                                                                                                                                        }
                                                                                                                                                        if (!z15) {
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th78) {
                                                                                                                                                try {
                                                                                                                                                    Throwable cause41 = th78.getCause();
                                                                                                                                                    if (cause41 == null) {
                                                                                                                                                        throw th78;
                                                                                                                                                    }
                                                                                                                                                    throw cause41;
                                                                                                                                                } catch (IOException unused7) {
                                                                                                                                                    int i822 = $10 + 7;
                                                                                                                                                    $11 = i822 % 128;
                                                                                                                                                    int i832 = i822 % 2;
                                                                                                                                                    byte[] bArr302 = $$a;
                                                                                                                                                    Class<?> cls362 = Class.forName($$c(bArr302[193], bArr302[21], s16));
                                                                                                                                                    byte b832 = bArr302[66];
                                                                                                                                                    byte b842 = bArr302[342];
                                                                                                                                                    cls362.getMethod($$c(b832, b842, (short) (b842 | 418)), null).invoke(newInstance7, null);
                                                                                                                                                    int i8422 = $10;
                                                                                                                                                    int i8522 = (i8422 & 47) + (i8422 | 47);
                                                                                                                                                    $11 = i8522 % 128;
                                                                                                                                                    int i8622 = i8522 % 2;
                                                                                                                                                    byte[] bArr3122 = $$a;
                                                                                                                                                    Object invoke622 = Class.class.getMethod($$c(bArr3122[21], (byte) (-bArr3122[107]), (short) 524), null).invoke(AFc1iSDK.class, null);
                                                                                                                                                    Class<?> cls3722 = Class.forName($$c(bArr3122[1], bArr3122[31], (short) 876));
                                                                                                                                                    Class<?>[] clsArr522 = new Class[2];
                                                                                                                                                    short s1722 = (short) 944;
                                                                                                                                                    clsArr522[0] = Class.forName($$c(bArr3122[15], bArr3122[21], s1722));
                                                                                                                                                    byte b8522 = bArr3122[342];
                                                                                                                                                    byte b8622 = bArr3122[21];
                                                                                                                                                    clsArr522[1] = Class.forName($$c(b8522, b8622, (short) (b8622 | 642)));
                                                                                                                                                    Constructor<?> declaredConstructor22 = cls3722.getDeclaredConstructor(clsArr522);
                                                                                                                                                    Object[] objArr2222 = new Object[2];
                                                                                                                                                    objArr2222[0] = Class.forName($$c(bArr3122[15], bArr3122[21], s1722)).getMethod($$c(bArr3122[92], bArr3122[6], bArr3122[861]), byte[].class).invoke(null, invoke5);
                                                                                                                                                    objArr2222[1] = invoke622;
                                                                                                                                                    newInstance = declaredConstructor22.newInstance(objArr2222);
                                                                                                                                                    Class<?> cls3822 = Class.forName($$c(bArr3122[49], bArr3122[31], (short) 761));
                                                                                                                                                    byte b8722 = bArr3122[29];
                                                                                                                                                    Field declaredField42 = cls3822.getDeclaredField($$c(b8722, b8722, (short) ($$b & 957)));
                                                                                                                                                    declaredField42.setAccessible(true);
                                                                                                                                                    Object obj2522 = declaredField42.get(invoke622);
                                                                                                                                                    Class<?> cls3922 = obj2522.getClass();
                                                                                                                                                    byte b8822 = bArr3122[574];
                                                                                                                                                    Field declaredField222 = cls3922.getDeclaredField($$c(b8822, bArr3122[60], b8822));
                                                                                                                                                    declaredField222.setAccessible(true);
                                                                                                                                                    Field declaredField322 = cls3922.getDeclaredField($$c((byte) (-bArr3122[254]), bArr3122[60], (short) 462));
                                                                                                                                                    declaredField322.setAccessible(true);
                                                                                                                                                    Object obj2622 = declaredField222.get(obj2522);
                                                                                                                                                    Object obj2722 = declaredField322.get(obj2522);
                                                                                                                                                    Object obj2822 = declaredField42.get(newInstance);
                                                                                                                                                    ArrayList arrayList22 = new ArrayList((List) obj2622);
                                                                                                                                                    Class<?> componentType22 = obj2722.getClass().getComponentType();
                                                                                                                                                    length = Array.getLength(obj2722);
                                                                                                                                                    Object newInstance822 = Array.newInstance(componentType22, length);
                                                                                                                                                    i18 = 0;
                                                                                                                                                    while (true) {
                                                                                                                                                        if ((i18 < length ? (char) 23 : '\n') != 23) {
                                                                                                                                                            break;
                                                                                                                                                        }
                                                                                                                                                        cls5 = cls3;
                                                                                                                                                        try {
                                                                                                                                                            Array.set(newInstance822, i18, Array.get(obj2722, i18));
                                                                                                                                                            i18 = (((i18 + 72) - 1) - 69) - 1;
                                                                                                                                                            cls3 = cls5;
                                                                                                                                                        } catch (Exception e13) {
                                                                                                                                                            e = e13;
                                                                                                                                                            Exception exc = e;
                                                                                                                                                            try {
                                                                                                                                                                StringBuilder sb8 = new StringBuilder();
                                                                                                                                                                byte[] bArr32 = $$a;
                                                                                                                                                                byte b89 = bArr32[66];
                                                                                                                                                                byte b90 = bArr32[176];
                                                                                                                                                                sb8.append($$c(b89, (byte) (((b90 | (-1)) << 1) - (b90 ^ (-1))), (short) 683));
                                                                                                                                                                sb8.append(invoke622);
                                                                                                                                                                try {
                                                                                                                                                                    sb8.append($$c(bArr32[6], (byte) (-bArr32[335]), (short) 790));
                                                                                                                                                                    try {
                                                                                                                                                                        Object[] objArr23 = {sb8.toString(), exc};
                                                                                                                                                                        byte b91 = bArr32[15];
                                                                                                                                                                        byte b92 = bArr32[21];
                                                                                                                                                                        throw ((Throwable) Class.forName($$c(b91, b92, (short) ((b92 ^ 178) | (b92 & 178)))).getDeclaredConstructor(cls2, Throwable.class).newInstance(objArr23));
                                                                                                                                                                        break;
                                                                                                                                                                    } catch (Throwable th79) {
                                                                                                                                                                        Throwable cause42 = th79.getCause();
                                                                                                                                                                        if (cause42 == null) {
                                                                                                                                                                            throw th79;
                                                                                                                                                                        }
                                                                                                                                                                        throw cause42;
                                                                                                                                                                    }
                                                                                                                                                                } catch (Throwable th80) {
                                                                                                                                                                    th = th80;
                                                                                                                                                                }
                                                                                                                                                            } catch (Throwable th81) {
                                                                                                                                                                th = th81;
                                                                                                                                                                obj3 = th;
                                                                                                                                                                i19 = 1;
                                                                                                                                                                i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                                                                while (true) {
                                                                                                                                                                    if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                                                                    }
                                                                                                                                                                    i20++;
                                                                                                                                                                    i19 = 1;
                                                                                                                                                                }
                                                                                                                                                                if (z17) {
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    declaredField222.set(obj2822, arrayList22);
                                                                                                                                                    declaredField322.set(obj2822, newInstance822);
                                                                                                                                                    if (getLevel == null) {
                                                                                                                                                        getLevel = newInstance;
                                                                                                                                                    }
                                                                                                                                                    if (!z15) {
                                                                                                                                                        try {
                                                                                                                                                            byte[] bArr33 = $$a;
                                                                                                                                                            try {
                                                                                                                                                                Class<?> cls40 = Class.forName($$c(bArr33[342], bArr33[31], (short) 790));
                                                                                                                                                                try {
                                                                                                                                                                    String $$c8 = $$c(bArr33[106], bArr33[12], bArr33[144]);
                                                                                                                                                                    Class<?>[] clsArr6 = new Class[2];
                                                                                                                                                                    clsArr6[0] = cls2;
                                                                                                                                                                    try {
                                                                                                                                                                        byte b93 = bArr33[342];
                                                                                                                                                                        byte b94 = bArr33[21];
                                                                                                                                                                        clsArr6[1] = Class.forName($$c(b93, b94, (short) ((b94 ^ 642) | (b94 & 642))));
                                                                                                                                                                        Method declaredMethod3 = cls40.getDeclaredMethod($$c8, clsArr6);
                                                                                                                                                                        declaredMethod3.setAccessible(true);
                                                                                                                                                                        Object[] objArr24 = new Object[2];
                                                                                                                                                                        objArr24[0] = str2;
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    objArr24[1] = Class.class.getMethod($$c(bArr33[21], (byte) (-bArr33[107]), (short) 524), null).invoke(AFc1iSDK.class, null);
                                                                                                                                                                                    Object invoke7 = declaredMethod3.invoke(newInstance, objArr24);
                                                                                                                                                                                    if ((invoke7 != null ? '*' : '/') != '/') {
                                                                                                                                                                                        byte b95 = bArr33[66];
                                                                                                                                                                                        try {
                                                                                                                                                                                            byte b96 = bArr33[342];
                                                                                                                                                                                            cls40.getDeclaredMethod($$c(b95, b96, (short) ((b96 ^ 418) | (b96 & 418))), new Class[0]).invoke(newInstance, new Object[0]);
                                                                                                                                                                                        } catch (Throwable th82) {
                                                                                                                                                                                            obj3 = th82;
                                                                                                                                                                                            i19 = 1;
                                                                                                                                                                                            i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                                                                                            while (true) {
                                                                                                                                                                                                if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                                                                                                }
                                                                                                                                                                                                i20++;
                                                                                                                                                                                                i19 = 1;
                                                                                                                                                                                            }
                                                                                                                                                                                            if (z17) {
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    obj14 = invoke7;
                                                                                                                                                                                    if (obj14 != null) {
                                                                                                                                                                                    }
                                                                                                                                                                                } catch (Throwable th83) {
                                                                                                                                                                                    th = th83;
                                                                                                                                                                                    obj3 = th;
                                                                                                                                                                                    i19 = 1;
                                                                                                                                                                                    i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                                                                                    while (true) {
                                                                                                                                                                                        if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                                                                                        }
                                                                                                                                                                                        i20++;
                                                                                                                                                                                        i19 = 1;
                                                                                                                                                                                    }
                                                                                                                                                                                    if (z17) {
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            } catch (Throwable th84) {
                                                                                                                                                                                th = th84;
                                                                                                                                                                                Throwable th85 = th;
                                                                                                                                                                                Throwable cause43 = th85.getCause();
                                                                                                                                                                                if (cause43 == null) {
                                                                                                                                                                                    throw th85;
                                                                                                                                                                                }
                                                                                                                                                                                throw cause43;
                                                                                                                                                                            }
                                                                                                                                                                        } catch (Throwable th86) {
                                                                                                                                                                            th = th86;
                                                                                                                                                                        }
                                                                                                                                                                    } catch (Throwable th87) {
                                                                                                                                                                        obj3 = th87;
                                                                                                                                                                    }
                                                                                                                                                                } catch (Throwable th88) {
                                                                                                                                                                    obj3 = th88;
                                                                                                                                                                    i19 = 1;
                                                                                                                                                                    i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                                                                    while (true) {
                                                                                                                                                                        if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                                                                        }
                                                                                                                                                                        i20++;
                                                                                                                                                                        i19 = 1;
                                                                                                                                                                    }
                                                                                                                                                                    if (z17) {
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            } catch (Throwable th89) {
                                                                                                                                                                th = th89;
                                                                                                                                                                obj3 = th;
                                                                                                                                                                i19 = 1;
                                                                                                                                                                i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                                                                while (true) {
                                                                                                                                                                    if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                                                                    }
                                                                                                                                                                    i20++;
                                                                                                                                                                    i19 = 1;
                                                                                                                                                                }
                                                                                                                                                                if (z17) {
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        } catch (Throwable th90) {
                                                                                                                                                            th = th90;
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        try {
                                                                                                                                                            byte[] bArr34 = $$a;
                                                                                                                                                            try {
                                                                                                                                                                byte b97 = bArr34[342];
                                                                                                                                                                byte b98 = bArr34[21];
                                                                                                                                                                declaredMethod = Class.forName($$c(b97, b98, (short) ((b98 ^ 642) | (b98 & 642)))).getDeclaredMethod($$c(bArr34[106], bArr34[12], bArr34[144]), cls2);
                                                                                                                                                            } catch (Throwable th91) {
                                                                                                                                                                th = th91;
                                                                                                                                                                obj3 = th;
                                                                                                                                                                i19 = 1;
                                                                                                                                                                i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                                                                while (true) {
                                                                                                                                                                    if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                                                                    }
                                                                                                                                                                    i20++;
                                                                                                                                                                    i19 = 1;
                                                                                                                                                                }
                                                                                                                                                                if (z17) {
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        } catch (Throwable th92) {
                                                                                                                                                            th = th92;
                                                                                                                                                        }
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                declaredMethod.setAccessible(true);
                                                                                                                                                                obj14 = declaredMethod.invoke(newInstance, str2);
                                                                                                                                                                if (obj14 != null) {
                                                                                                                                                                }
                                                                                                                                                            } catch (InvocationTargetException e14) {
                                                                                                                                                                try {
                                                                                                                                                                    throw ((Exception) e14.getCause());
                                                                                                                                                                    break loop0;
                                                                                                                                                                } catch (ClassNotFoundException unused8) {
                                                                                                                                                                    obj14 = null;
                                                                                                                                                                    if (obj14 != null) {
                                                                                                                                                                        try {
                                                                                                                                                                            cls14 = (Class) obj14;
                                                                                                                                                                            byte[] bArr35 = $$a;
                                                                                                                                                                            try {
                                                                                                                                                                                str3 = $$c(bArr35[307], bArr35[342], (short) 434);
                                                                                                                                                                                Constructor declaredConstructor3 = cls14.getDeclaredConstructor(Object.class, Boolean.TYPE);
                                                                                                                                                                                declaredConstructor3.setAccessible(true);
                                                                                                                                                                                Object[] objArr25 = new Object[2];
                                                                                                                                                                                objArr25[0] = newInstance;
                                                                                                                                                                                objArr25[1] = Boolean.valueOf(!z15);
                                                                                                                                                                                afErrorLogForExcManagerOnly = declaredConstructor3.newInstance(objArr25);
                                                                                                                                                                                bArr4 = new byte[6860];
                                                                                                                                                                                InputStream resourceAsStream = AFc1iSDK.class.getResourceAsStream($$c(bArr35[44], (byte) (-bArr35[322]), (short) 1027));
                                                                                                                                                                                int i87 = $11;
                                                                                                                                                                                int i88 = ((i87 | 85) << 1) - (i87 ^ 85);
                                                                                                                                                                                $10 = i88 % 128;
                                                                                                                                                                                int i89 = i88 % 2;
                                                                                                                                                                                try {
                                                                                                                                                                                    short s18 = (short) 604;
                                                                                                                                                                                    Object newInstance9 = Class.forName($$c(bArr35[350], bArr35[21], s18)).getDeclaredConstructor(Class.forName($$c(bArr35[15], bArr35[21], bArr35[6]))).newInstance(resourceAsStream);
                                                                                                                                                                                    try {
                                                                                                                                                                                        Class.forName($$c(bArr35[350], bArr35[21], s18)).getMethod($$c(bArr35[106], bArr35[62], (short) 841), byte[].class).invoke(newInstance9, bArr4);
                                                                                                                                                                                        try {
                                                                                                                                                                                            Class<?> cls41 = Class.forName($$c(bArr35[350], bArr35[21], s18));
                                                                                                                                                                                            byte b99 = bArr35[66];
                                                                                                                                                                                            try {
                                                                                                                                                                                                byte b100 = bArr35[342];
                                                                                                                                                                                                cls41.getMethod($$c(b99, b100, (short) ((b100 ^ 418) | (b100 & 418))), null).invoke(newInstance9, null);
                                                                                                                                                                                                int i90 = $10;
                                                                                                                                                                                                int i91 = ((i90 | 47) << 1) - (i90 ^ 47);
                                                                                                                                                                                                $11 = i91 % 128;
                                                                                                                                                                                                int i92 = i91 % 2;
                                                                                                                                                                                                try {
                                                                                                                                                                                                    i15 = 6819;
                                                                                                                                                                                                    cls = cls2;
                                                                                                                                                                                                    z19 = z12;
                                                                                                                                                                                                    z13 = z15;
                                                                                                                                                                                                    i14 = Math.abs(i16);
                                                                                                                                                                                                    bArr = bArr4;
                                                                                                                                                                                                } catch (Throwable th93) {
                                                                                                                                                                                                    th = th93;
                                                                                                                                                                                                    obj3 = th;
                                                                                                                                                                                                    i19 = 1;
                                                                                                                                                                                                    i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                                                                                                    while (true) {
                                                                                                                                                                                                        if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                                                                                                        }
                                                                                                                                                                                                        i20++;
                                                                                                                                                                                                        i19 = 1;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (z17) {
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            } catch (Throwable th94) {
                                                                                                                                                                                                th = th94;
                                                                                                                                                                                                Throwable th95 = th;
                                                                                                                                                                                                Throwable cause44 = th95.getCause();
                                                                                                                                                                                                if (cause44 == null) {
                                                                                                                                                                                                    throw th95;
                                                                                                                                                                                                }
                                                                                                                                                                                                throw cause44;
                                                                                                                                                                                            }
                                                                                                                                                                                        } catch (Throwable th96) {
                                                                                                                                                                                            th = th96;
                                                                                                                                                                                        }
                                                                                                                                                                                    } catch (Throwable th97) {
                                                                                                                                                                                        Throwable cause45 = th97.getCause();
                                                                                                                                                                                        if (cause45 == null) {
                                                                                                                                                                                            throw th97;
                                                                                                                                                                                        }
                                                                                                                                                                                        throw cause45;
                                                                                                                                                                                    }
                                                                                                                                                                                } catch (Throwable th98) {
                                                                                                                                                                                    Throwable cause46 = th98.getCause();
                                                                                                                                                                                    if (cause46 == null) {
                                                                                                                                                                                        throw th98;
                                                                                                                                                                                    }
                                                                                                                                                                                    throw cause46;
                                                                                                                                                                                }
                                                                                                                                                                            } catch (Throwable th99) {
                                                                                                                                                                                th = th99;
                                                                                                                                                                            }
                                                                                                                                                                        } catch (Throwable th100) {
                                                                                                                                                                            th = th100;
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                        Constructor declaredConstructor4 = cls3.getDeclaredConstructor(Object.class, Boolean.TYPE);
                                                                                                                                                                        declaredConstructor4.setAccessible(true);
                                                                                                                                                                        Object[] objArr26 = new Object[2];
                                                                                                                                                                        objArr26[0] = newInstance;
                                                                                                                                                                        if (!z15) {
                                                                                                                                                                            int i93 = $11 + 99;
                                                                                                                                                                            $10 = i93 % 128;
                                                                                                                                                                            int i94 = i93 % 2;
                                                                                                                                                                            z16 = true;
                                                                                                                                                                        } else {
                                                                                                                                                                            z16 = false;
                                                                                                                                                                        }
                                                                                                                                                                        objArr26[1] = Boolean.valueOf(z16);
                                                                                                                                                                        afErrorLogForExcManagerOnly = declaredConstructor4.newInstance(objArr26);
                                                                                                                                                                        int i95 = ($10 + 36) - 1;
                                                                                                                                                                        $11 = i95 % 128;
                                                                                                                                                                        int i96 = i95 % 2;
                                                                                                                                                                        z10 = true;
                                                                                                                                                                        i10 = 0;
                                                                                                                                                                        int i622 = (i11 - 102) - 1;
                                                                                                                                                                        i242 = ((i622 & 104) << 1) + (i622 ^ 104);
                                                                                                                                                                        i23 = 1;
                                                                                                                                                                        i22 = i10;
                                                                                                                                                                        zArr42 = zArr;
                                                                                                                                                                        $$c = str;
                                                                                                                                                                        zArr52 = zArr3;
                                                                                                                                                                        objArr32 = objArr;
                                                                                                                                                                        zArr62 = zArr2;
                                                                                                                                                                        cls = cls2;
                                                                                                                                                                        z19 = z12;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        } catch (Throwable th101) {
                                                                                                                                                            obj3 = th101;
                                                                                                                                                            i19 = 1;
                                                                                                                                                            i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                                                            while (true) {
                                                                                                                                                                if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                                                                }
                                                                                                                                                                i20++;
                                                                                                                                                                i19 = 1;
                                                                                                                                                            }
                                                                                                                                                            if (z17) {
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th102) {
                                                                                                                                            Throwable cause47 = th102.getCause();
                                                                                                                                            if (cause47 == null) {
                                                                                                                                                throw th102;
                                                                                                                                            }
                                                                                                                                            throw cause47;
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th103) {
                                                                                                                                        Throwable cause48 = th103.getCause();
                                                                                                                                        if (cause48 == null) {
                                                                                                                                            throw th103;
                                                                                                                                        }
                                                                                                                                        throw cause48;
                                                                                                                                    }
                                                                                                                                } catch (Throwable th104) {
                                                                                                                                    th = th104;
                                                                                                                                    Throwable th105 = th;
                                                                                                                                    Throwable cause49 = th105.getCause();
                                                                                                                                    if (cause49 == null) {
                                                                                                                                        throw th105;
                                                                                                                                    }
                                                                                                                                    throw cause49;
                                                                                                                                }
                                                                                                                            } catch (Throwable th106) {
                                                                                                                                th = th106;
                                                                                                                            }
                                                                                                                        } catch (Throwable th107) {
                                                                                                                            th = th107;
                                                                                                                            obj3 = th;
                                                                                                                            i19 = 1;
                                                                                                                            i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                                            while (true) {
                                                                                                                                if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                                                }
                                                                                                                                i20++;
                                                                                                                                i19 = 1;
                                                                                                                            }
                                                                                                                            if (z17) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if (!z15) {
                                                                                                                    }
                                                                                                                    i15 = 6819;
                                                                                                                    cls = cls2;
                                                                                                                    z19 = z12;
                                                                                                                    z13 = z15;
                                                                                                                    i14 = Math.abs(i16);
                                                                                                                    bArr = bArr4;
                                                                                                                } catch (Throwable th108) {
                                                                                                                    th = th108;
                                                                                                                    Throwable th109 = th;
                                                                                                                    Throwable cause50 = th109.getCause();
                                                                                                                    if (cause50 == null) {
                                                                                                                        throw th109;
                                                                                                                    }
                                                                                                                    throw cause50;
                                                                                                                }
                                                                                                            } catch (Throwable th110) {
                                                                                                                th = th110;
                                                                                                            }
                                                                                                        } catch (Throwable th111) {
                                                                                                            Throwable cause51 = th111.getCause();
                                                                                                            if (cause51 == null) {
                                                                                                                throw th111;
                                                                                                            }
                                                                                                            throw cause51;
                                                                                                        }
                                                                                                    } catch (Throwable th112) {
                                                                                                        th = th112;
                                                                                                        z12 = z19;
                                                                                                        cls2 = cls;
                                                                                                        obj3 = th;
                                                                                                        i19 = 1;
                                                                                                        i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                        while (true) {
                                                                                                            if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                            }
                                                                                                            i20++;
                                                                                                            i19 = 1;
                                                                                                        }
                                                                                                        if (z17) {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th113) {
                                                                                            th = th113;
                                                                                            th3 = th;
                                                                                            try {
                                                                                                cause5 = th3.getCause();
                                                                                                if (cause5 != null) {
                                                                                                    throw th3;
                                                                                                }
                                                                                                throw cause5;
                                                                                            } catch (Throwable th114) {
                                                                                                obj3 = th114;
                                                                                                z11 = z10;
                                                                                                objArr = objArr32;
                                                                                                z12 = z19;
                                                                                                zArr2 = zArr62;
                                                                                                i11 = i242;
                                                                                                cls2 = cls;
                                                                                                zArr3 = zArr52;
                                                                                                i19 = 1;
                                                                                                i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                                while (true) {
                                                                                                    if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                                    }
                                                                                                    i20++;
                                                                                                    i19 = 1;
                                                                                                }
                                                                                                if (z17) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th115) {
                                                                                        th = th115;
                                                                                        str = $$c;
                                                                                        th3 = th;
                                                                                        cause5 = th3.getCause();
                                                                                        if (cause5 != null) {
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th116) {
                                                                                    th = th116;
                                                                                    zArr = zArr42;
                                                                                }
                                                                            } else {
                                                                                zArr = zArr42;
                                                                                str = $$c;
                                                                            }
                                                                            try {
                                                                                StringBuilder sb9 = new StringBuilder();
                                                                                byte[] bArr36 = $$a;
                                                                                byte b101 = bArr36[66];
                                                                                byte b102 = (byte) (bArr36[176] - 1);
                                                                                z11 = z10;
                                                                                try {
                                                                                    sb9.append($$c(b101, b102, (short) ((b102 & 641) | (b102 ^ 641))));
                                                                                    sb9.append(obj15);
                                                                                    try {
                                                                                        sb9.append($$c(bArr36[6], (byte) (-bArr36[335]), (short) 790));
                                                                                        try {
                                                                                            Object[] objArr27 = {sb9.toString()};
                                                                                            byte b103 = bArr36[15];
                                                                                            byte b104 = bArr36[21];
                                                                                            throw ((Throwable) Class.forName($$c(b103, b104, (short) (b104 | 178))).getDeclaredConstructor(cls).newInstance(objArr27));
                                                                                            break;
                                                                                        } catch (Throwable th117) {
                                                                                            Throwable cause52 = th117.getCause();
                                                                                            if (cause52 == null) {
                                                                                                throw th117;
                                                                                            }
                                                                                            throw cause52;
                                                                                        }
                                                                                    } catch (Throwable th118) {
                                                                                        obj3 = th118;
                                                                                        objArr = objArr32;
                                                                                        z12 = z19;
                                                                                        zArr2 = zArr62;
                                                                                        i11 = i242;
                                                                                        cls2 = cls;
                                                                                        zArr3 = zArr52;
                                                                                        i19 = 1;
                                                                                        i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                        while (true) {
                                                                                            if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                            }
                                                                                            i20++;
                                                                                            i19 = 1;
                                                                                        }
                                                                                        if (z17) {
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th119) {
                                                                                    th = th119;
                                                                                    obj3 = th;
                                                                                    objArr = objArr32;
                                                                                    z12 = z19;
                                                                                    zArr2 = zArr62;
                                                                                    i11 = i242;
                                                                                    cls2 = cls;
                                                                                    zArr3 = zArr52;
                                                                                    i19 = 1;
                                                                                    i20 = (i11 ^ 1) + ((i11 & 1) << 1);
                                                                                    while (true) {
                                                                                        if ((i20 < 7 ? i19 : 0) != i19) {
                                                                                        }
                                                                                        i20++;
                                                                                        i19 = 1;
                                                                                    }
                                                                                    if (z17) {
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th120) {
                                                                                th = th120;
                                                                                z11 = z10;
                                                                            }
                                                                        }
                                                                        byte b342 = bArr19[342];
                                                                        cls13.getMethod($$c(b33, b342, (short) ((b342 ^ 418) | (b342 & 418))), null).invoke(newInstance4, null);
                                                                        i14 = 20;
                                                                        i15 = 7196;
                                                                        String str32 = str;
                                                                        Class cls142 = null;
                                                                        while (true) {
                                                                            int i522 = i14 + 61;
                                                                            byte b352 = bArr[((i14 | 6839) << 1) - (i14 ^ 6839)];
                                                                            bArr[i522] = (byte) (((b352 | (-106)) << 1) - (b352 ^ (-106)));
                                                                            int length22 = bArr.length;
                                                                            int i532 = -i14;
                                                                            Object[] objArr102 = {bArr, Integer.valueOf(i14), Integer.valueOf((length22 ^ i532) + ((length22 & i532) << 1))};
                                                                            bArr2 = $$a;
                                                                            Class<?> cls152 = Class.forName($$c((byte) ((bArr2[193] - 0) - 1), bArr2[21], (short) 903));
                                                                            Class<?> cls162 = Integer.TYPE;
                                                                            InputStream inputStream22 = (InputStream) cls152.getDeclaredConstructor(byte[].class, cls162, cls162).newInstance(objArr102);
                                                                            obj13 = afErrorLogForExcManagerOnly;
                                                                            if (!(obj13 != null)) {
                                                                            }
                                                                            Object[] objArr152 = {Long.valueOf(16)};
                                                                            Class<?> cls212 = Class.forName($$c(bArr2[15], bArr2[21], bArr2[6]));
                                                                            byte b472 = bArr2[92];
                                                                            byte b482 = bArr2[66];
                                                                            ((Long) cls212.getMethod($$c(b472, b482, (short) ((b482 ^ 523) | (b482 & 523))), Long.TYPE).invoke(inputStream, objArr152)).longValue();
                                                                            if (!z13) {
                                                                            }
                                                                            if (!z15) {
                                                                            }
                                                                            i15 = 6819;
                                                                            cls = cls2;
                                                                            z19 = z12;
                                                                            z13 = z15;
                                                                            i14 = Math.abs(i16);
                                                                            bArr = bArr4;
                                                                        }
                                                                    } catch (Throwable th121) {
                                                                        th = th121;
                                                                        Throwable th122 = th;
                                                                        Throwable cause53 = th122.getCause();
                                                                        if (cause53 == null) {
                                                                            throw th122;
                                                                        }
                                                                        throw cause53;
                                                                    }
                                                                    Class<?> cls132 = Class.forName($$c(bArr19[350], bArr19[21], s12));
                                                                    byte b332 = bArr19[66];
                                                                } catch (Throwable th123) {
                                                                    th = th123;
                                                                }
                                                                Class.forName($$c(bArr19[350], bArr19[21], s12)).getMethod($$c(bArr19[106], bArr19[62], (short) 841), byte[].class).invoke(newInstance4, bArr);
                                                            } catch (Throwable th124) {
                                                                Throwable cause54 = th124.getCause();
                                                                if (cause54 == null) {
                                                                    throw th124;
                                                                }
                                                                throw cause54;
                                                            }
                                                            clsArr2[0] = Class.forName($$c(bArr19[15], bArr19[21], bArr19[6]));
                                                            Object newInstance42 = cls12.getDeclaredConstructor(clsArr2).newInstance(objArr9);
                                                        } catch (Throwable th125) {
                                                            th = th125;
                                                            Throwable th126 = th;
                                                            cause = th126.getCause();
                                                            if (cause != null) {
                                                                throw th126;
                                                            }
                                                            throw cause;
                                                        }
                                                    } catch (Throwable th127) {
                                                        th = th127;
                                                        Throwable th1262 = th;
                                                        cause = th1262.getCause();
                                                        if (cause != null) {
                                                        }
                                                    }
                                                    Object[] objArr92 = {AFc1iSDK.class.getResourceAsStream($$c(bArr19[44], (byte) (-bArr19[322]), (short) 402))};
                                                    short s122 = (short) 604;
                                                    Class<?> cls122 = Class.forName($$c(bArr19[350], bArr19[21], s122));
                                                    Class<?>[] clsArr22 = new Class[1];
                                                    i11 = i242;
                                                } catch (Throwable th128) {
                                                    th = th128;
                                                }
                                                zArr = zArr42;
                                                str = $$c;
                                                z11 = z10;
                                                if (z13) {
                                                }
                                                bArr = new byte[7236];
                                                byte[] bArr192 = $$a;
                                            } else {
                                                z13 = zArr42[i242];
                                                obj2 = objArr32[i242];
                                                z14 = zArr52[i242];
                                            }
                                            int i6222 = (i11 - 102) - 1;
                                            i242 = ((i6222 & 104) << 1) + (i6222 ^ 104);
                                            i23 = 1;
                                            i22 = i10;
                                            zArr42 = zArr;
                                            $$c = str;
                                            zArr52 = zArr3;
                                            objArr32 = objArr;
                                            zArr62 = zArr2;
                                            cls = cls2;
                                            z19 = z12;
                                        } else {
                                            zArr = zArr42;
                                            str = $$c;
                                            z11 = z10;
                                            objArr = objArr32;
                                            i10 = i22;
                                            z12 = z19;
                                            zArr2 = zArr62;
                                            i11 = i242;
                                            cls2 = cls;
                                            zArr3 = zArr52;
                                        }
                                        z10 = z11;
                                        int i62222 = (i11 - 102) - 1;
                                        i242 = ((i62222 & 104) << 1) + (i62222 ^ 104);
                                        i23 = 1;
                                        i22 = i10;
                                        zArr42 = zArr;
                                        $$c = str;
                                        zArr52 = zArr3;
                                        objArr32 = objArr;
                                        zArr62 = zArr2;
                                        cls = cls2;
                                        z19 = z12;
                                    }
                                }
                                z18 = false;
                                zArr62[0] = z18;
                                zArr62[1] = (i21 >= 21 ? 'Q' : 'X') == 'Q';
                                zArr62[4] = i21 >= 21;
                                z10 = false;
                                int i2422 = 0;
                                loop0: while (!z10) {
                                }
                            }
                            invoke3 = null;
                            cls = String.class;
                            if (invoke == null) {
                            }
                            if (invoke3 != null) {
                            }
                            if (invoke2 == null) {
                                byte[] bArr112 = $$a;
                                short s112 = (short) 146;
                                invoke2 = Class.forName($$c(bArr112[12], bArr112[21], s112)).getDeclaredConstructor(Class.forName($$c(bArr112[12], bArr112[21], s112)), cls).newInstance(invoke, $$c(bArr112[60], bArr112[342], (short) 770));
                            }
                            byte[] bArr822 = $$a;
                            short s1022 = (short) 146;
                            Object[] objArr322 = (Object[]) Array.newInstance(Class.forName($$c(bArr822[12], bArr822[21], s1022)), 7);
                            objArr322[0] = null;
                            objArr322[1] = invoke2;
                            objArr322[2] = invoke;
                            objArr322[3] = invoke3;
                            objArr322[4] = invoke2;
                            objArr322[5] = invoke;
                            objArr322[6] = invoke3;
                            boolean[] zArr422 = {false, true, true, true, true, true, true};
                            boolean[] zArr522 = {false, false, false, false, true, true, true};
                            boolean[] zArr622 = {false, false, true, true, false, true, true};
                            byte b1522 = bArr822[574];
                            byte b1622 = bArr822[350];
                            Class<?> cls822 = Class.forName($$c(b1522, b1622, (short) ((b1622 ^ 904) | (b1622 & 904))));
                            i21 = cls822.getDeclaredField($$c(bArr822[119], (byte) (-bArr822[681]), (short) 476)).getInt(cls822);
                            if (i21 < 34) {
                            }
                            if (i21 != 29) {
                            }
                            z18 = false;
                            zArr622[0] = z18;
                            zArr622[1] = (i21 >= 21 ? 'Q' : 'X') == 'Q';
                            zArr622[4] = i21 >= 21;
                            z10 = false;
                            int i24222 = 0;
                            loop0: while (!z10) {
                            }
                        }
                        if (obj != null) {
                        }
                        invoke3 = null;
                        cls = String.class;
                        if (invoke == null) {
                        }
                        if (invoke3 != null) {
                        }
                        if (invoke2 == null) {
                        }
                        byte[] bArr8222 = $$a;
                        short s10222 = (short) 146;
                        Object[] objArr3222 = (Object[]) Array.newInstance(Class.forName($$c(bArr8222[12], bArr8222[21], s10222)), 7);
                        objArr3222[0] = null;
                        objArr3222[1] = invoke2;
                        objArr3222[2] = invoke;
                        objArr3222[3] = invoke3;
                        objArr3222[4] = invoke2;
                        objArr3222[5] = invoke;
                        objArr3222[6] = invoke3;
                        boolean[] zArr4222 = {false, true, true, true, true, true, true};
                        boolean[] zArr5222 = {false, false, false, false, true, true, true};
                        boolean[] zArr6222 = {false, false, true, true, false, true, true};
                        byte b15222 = bArr8222[574];
                        byte b16222 = bArr8222[350];
                        Class<?> cls8222 = Class.forName($$c(b15222, b16222, (short) ((b16222 ^ 904) | (b16222 & 904))));
                        i21 = cls8222.getDeclaredField($$c(bArr8222[119], (byte) (-bArr8222[681]), (short) 476)).getInt(cls8222);
                        if (i21 < 34) {
                        }
                        if (i21 != 29) {
                        }
                        z18 = false;
                        zArr6222[0] = z18;
                        zArr6222[1] = (i21 >= 21 ? 'Q' : 'X') == 'Q';
                        zArr6222[4] = i21 >= 21;
                        z10 = false;
                        int i242222 = 0;
                        loop0: while (!z10) {
                        }
                    }
                    invoke2 = null;
                    if (obj != null) {
                    }
                    invoke3 = null;
                    cls = String.class;
                    if (invoke == null) {
                    }
                    if (invoke3 != null) {
                    }
                    if (invoke2 == null) {
                    }
                    byte[] bArr82222 = $$a;
                    short s102222 = (short) 146;
                    Object[] objArr32222 = (Object[]) Array.newInstance(Class.forName($$c(bArr82222[12], bArr82222[21], s102222)), 7);
                    objArr32222[0] = null;
                    objArr32222[1] = invoke2;
                    objArr32222[2] = invoke;
                    objArr32222[3] = invoke3;
                    objArr32222[4] = invoke2;
                    objArr32222[5] = invoke;
                    objArr32222[6] = invoke3;
                    boolean[] zArr42222 = {false, true, true, true, true, true, true};
                    boolean[] zArr52222 = {false, false, false, false, true, true, true};
                    boolean[] zArr62222 = {false, false, true, true, false, true, true};
                    byte b152222 = bArr82222[574];
                    byte b162222 = bArr82222[350];
                    Class<?> cls82222 = Class.forName($$c(b152222, b162222, (short) ((b162222 ^ 904) | (b162222 & 904))));
                    i21 = cls82222.getDeclaredField($$c(bArr82222[119], (byte) (-bArr82222[681]), (short) 476)).getInt(cls82222);
                    if (i21 < 34) {
                    }
                    if (i21 != 29) {
                    }
                    z18 = false;
                    zArr62222[0] = z18;
                    zArr62222[1] = (i21 >= 21 ? 'Q' : 'X') == 'Q';
                    zArr62222[4] = i21 >= 21;
                    z10 = false;
                    int i2422222 = 0;
                    loop0: while (!z10) {
                    }
                }
                if (obj != null) {
                }
                invoke2 = null;
                if (obj != null) {
                }
                invoke3 = null;
                cls = String.class;
                if (invoke == null) {
                }
                if (invoke3 != null) {
                }
                if (invoke2 == null) {
                }
                byte[] bArr822222 = $$a;
                short s1022222 = (short) 146;
                Object[] objArr322222 = (Object[]) Array.newInstance(Class.forName($$c(bArr822222[12], bArr822222[21], s1022222)), 7);
                objArr322222[0] = null;
                objArr322222[1] = invoke2;
                objArr322222[2] = invoke;
                objArr322222[3] = invoke3;
                objArr322222[4] = invoke2;
                objArr322222[5] = invoke;
                objArr322222[6] = invoke3;
                boolean[] zArr422222 = {false, true, true, true, true, true, true};
                boolean[] zArr522222 = {false, false, false, false, true, true, true};
                boolean[] zArr622222 = {false, false, true, true, false, true, true};
                byte b1522222 = bArr822222[574];
                byte b1622222 = bArr822222[350];
                Class<?> cls822222 = Class.forName($$c(b1522222, b1622222, (short) ((b1622222 ^ 904) | (b1622222 & 904))));
                i21 = cls822222.getDeclaredField($$c(bArr822222[119], (byte) (-bArr822222[681]), (short) 476)).getInt(cls822222);
                if (i21 < 34) {
                }
                if (i21 != 29) {
                }
                z18 = false;
                zArr622222[0] = z18;
                zArr622222[1] = (i21 >= 21 ? 'Q' : 'X') == 'Q';
                zArr622222[4] = i21 >= 21;
                z10 = false;
                int i24222222 = 0;
                loop0: while (!z10) {
                }
            }
            invoke = null;
            if (obj != null) {
            }
            invoke2 = null;
            if (obj != null) {
            }
            invoke3 = null;
            cls = String.class;
            if (invoke == null) {
            }
            if (invoke3 != null) {
            }
            if (invoke2 == null) {
            }
            byte[] bArr8222222 = $$a;
            short s10222222 = (short) 146;
            Object[] objArr3222222 = (Object[]) Array.newInstance(Class.forName($$c(bArr8222222[12], bArr8222222[21], s10222222)), 7);
            objArr3222222[0] = null;
            objArr3222222[1] = invoke2;
            objArr3222222[2] = invoke;
            objArr3222222[3] = invoke3;
            objArr3222222[4] = invoke2;
            objArr3222222[5] = invoke;
            objArr3222222[6] = invoke3;
            boolean[] zArr4222222 = {false, true, true, true, true, true, true};
            boolean[] zArr5222222 = {false, false, false, false, true, true, true};
            boolean[] zArr6222222 = {false, false, true, true, false, true, true};
            byte b15222222 = bArr8222222[574];
            byte b16222222 = bArr8222222[350];
            Class<?> cls8222222 = Class.forName($$c(b15222222, b16222222, (short) ((b16222222 ^ 904) | (b16222222 & 904))));
            i21 = cls8222222.getDeclaredField($$c(bArr8222222[119], (byte) (-bArr8222222[681]), (short) 476)).getInt(cls8222222);
            if (i21 < 34) {
            }
            if (i21 != 29) {
            }
            z18 = false;
            zArr6222222[0] = z18;
            zArr6222222[1] = (i21 >= 21 ? 'Q' : 'X') == 'Q';
            zArr6222222[4] = i21 >= 21;
            z10 = false;
            int i242222222 = 0;
            loop0: while (!z10) {
            }
            if (obj != null) {
            }
            invoke = null;
            if (obj != null) {
            }
            invoke2 = null;
            if (obj != null) {
            }
            invoke3 = null;
            cls = String.class;
            if (invoke == null) {
            }
            if (invoke3 != null) {
            }
            if (invoke2 == null) {
            }
            byte[] bArr82222222 = $$a;
            short s102222222 = (short) 146;
            Object[] objArr32222222 = (Object[]) Array.newInstance(Class.forName($$c(bArr82222222[12], bArr82222222[21], s102222222)), 7);
            objArr32222222[0] = null;
            objArr32222222[1] = invoke2;
            objArr32222222[2] = invoke;
            objArr32222222[3] = invoke3;
            objArr32222222[4] = invoke2;
            objArr32222222[5] = invoke;
            objArr32222222[6] = invoke3;
            boolean[] zArr42222222 = {false, true, true, true, true, true, true};
            boolean[] zArr52222222 = {false, false, false, false, true, true, true};
            boolean[] zArr62222222 = {false, false, true, true, false, true, true};
            byte b152222222 = bArr82222222[574];
            byte b162222222 = bArr82222222[350];
            Class<?> cls82222222 = Class.forName($$c(b152222222, b162222222, (short) ((b162222222 ^ 904) | (b162222222 & 904))));
            i21 = cls82222222.getDeclaredField($$c(bArr82222222[119], (byte) (-bArr82222222[681]), (short) 476)).getInt(cls82222222);
            if (i21 < 34) {
            }
            if (i21 != 29) {
            }
            z18 = false;
            zArr62222222[0] = z18;
            zArr62222222[1] = (i21 >= 21 ? 'Q' : 'X') == 'Q';
            zArr62222222[4] = i21 >= 21;
            z10 = false;
            int i2422222222 = 0;
            loop0: while (!z10) {
            }
        } catch (Exception e15) {
            throw new RuntimeException(e15);
        }
    }

    private AFc1iSDK() {
    }

    public static int AFInAppEventParameterName(Object obj) {
        int i10 = $10;
        int i11 = (i10 & 71) + (i10 | 71);
        int i12 = i11 % 128;
        $11 = i12;
        int i13 = i11 % 2;
        Object obj2 = afErrorLogForExcManagerOnly;
        int i14 = (i12 & 99) + (i12 | 99);
        int i15 = i14 % 128;
        $10 = i15;
        int i16 = i14 % 2;
        int i17 = (i15 + 86) - 1;
        $11 = i17 % 128;
        int i18 = i17 % 2;
        try {
            Object[] objArr = {obj};
            byte[] bArr = $$a;
            byte b9 = bArr[307];
            byte b10 = bArr[342];
            Class<?> cls = Class.forName($$c(b9, b10, (short) ((b10 ^ 323) | (b10 & 323))), true, (ClassLoader) getLevel);
            byte b11 = bArr[119];
            byte b12 = bArr[71];
            int intValue = ((Integer) cls.getMethod($$c(b11, b12, (short) ((b12 ^ Frame.OPCODE_BINARY_FRAME) | (b12 & Frame.OPCODE_BINARY_FRAME))), Object.class).invoke(obj2, objArr)).intValue();
            int i19 = ($11 + 16) - 1;
            $10 = i19 % 128;
            if ((i19 % 2 != 0 ? (char) 6 : '@') != 6) {
                return intValue;
            }
            throw null;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public static void init$0() {
        int i10;
        int i11 = $10;
        boolean z10 = true;
        int i12 = ((i11 | 45) << 1) - (i11 ^ 45);
        $11 = i12 % 128;
        if (i12 % 2 != 0) {
            z10 = false;
        }
        if (z10) {
            byte[] bArr = new byte[1049];
            System.arraycopy("+#È/Êò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;É5\u0007é\u00131Ãø?êË\rþÿñ\u000bÿ\u0019Ùüùÿ\u001fÝ\u0000\u000b\u0002ò\u0007é\u00131À\tñ\u00057ÙØ\u0004ý\röì\u0001þ\u000bõø1Ïþ\u0002\u0001\u0004\u0000ë\tøÿ\u0007é\u00131¾\u0003ø?êÇ\u0003\r!Ë\rþÿññ\bð\u0001\u0004\u00034½úCêË\nû\u0006>Ì\u000fñý\bøÿ\u0007é\u00131Ãø?êÇ\u0003\r\"Íþ\u000fæ.Ùüùÿ\u001fÝ\u0000\u000b\u0002ò\u0001óô\u000bü;¹ø\u0004ý\rö=ãÙ\u001fæöüû÷3Ýë3Õ\tìþ%Û\fûýñ\u000b\u0002û\u001cÏ\u0007þññ\bð\u0001\u0004\u00034¶\u000b\u0002ìGÖë\u0002ì\u0000ï,Ûû\u0005ð-Ùõ\u0003\u0007ó\r\u0000ï/àüù\u0001\u001fÙõ\u000b\u0002û\u0001óô\u000bü;¹ø\u0004ý\rö=èÝë0Ûû\u0005ò\tý\u0004ú\u0000üù\u0001\u0001óô\u000bü;¹ø\u0004ý\rö=êßì\f\u001fÝë3Õ\tìþ%Û\fûýñ\u0000ï/Ò\tý àüù\u0001\u001fÙõø\t\t\u0013÷\u0015ö¸ýM¸\u0003óþ\bÿüööQ²\u0005ýðI\u0013ø\u0014ö\u0013ú\u0012ö\u0013ö\u0016öùûÙ+Ïþ)Í\u000fõø\"íí\u000fò\u0006ï\rñ\"ëò\u0006\u0007é\u00131À\tñ\u00057éÕ\tìþ%Û\fûýññ\bð\u0001\u0004\u00034Ëïþ@ëÏþ'Ùû\u000bÿó÷\fï ë\u0002û\u0013ß\u0000ñ\u0007é\u00131Ãø?èáë\u0011\u0016Ùüùÿ\u001fÝ\u0000\u000b\u0002òû\fû\u001eÝë\u0007é\u00131Ãø?êÇ\u0003\r\"Íþ\u000fæ(Øÿ\u0002ùÿ\u001fÝ\u0000\u000b\u0002òñ\bð\u0001\u0004\u00034½úCÙØ\u0004ý\rö(Õû\nö\u0006\u0000÷\u0000ï/Õ\tìþ%Û\fûýñÉ\u0001ë\u00110É\u0001ë\u00110ý÷\u0005ï\rùùäê\u0004ý\u0003û\u000b\fã\u000fïþ\tñ\u0000ï,\u0000\r÷ê\u0014ùøíþ\u000fæ\u0014òýõ\u000bë\tñ\u000f\u0017á\u0005î\u000fí÷'íë\n!×\u0005ö\u0006õøÿõûú\fò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;ìùá0Æ\u0014\r÷%¯Êò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;Ê4\u0007é\u00131Ãø?¸\u0005û\nùõ\u0003ú\tú\u0006\u0016âûþ\u0001ô\u0000ï\"Ü\u0001ý\tñüùò\u0000=Ëïþû\u000bøñ\u0012ñBÃùø\rñ\u0002\u000bó<ëùá0Ç\u0013\r÷%þ\u0000ï1Ýí\u0002\u0001õÿ\r\u0013íë\nñ\bð\u0001\u0004\u00034Ëïþ@ëÜí\tñ\u000bóù#êô\u000b\u0002û\u0000ï.Ýý\u0003ê\u0007ö\u001fèí\u0013\u0013óõ\u000e\u0014çò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;ìùá0Ç\u0013\r÷%þ\u0007é\u00131Ãø?æÛû\u0005\u0014Øÿ\u0002ùÿ\u001fÝ\u0000\u000b\u0002ò\u0000ñ\u0015ã\u0007ó\r\u0007é\u00131Ãø?ãø\bË\u0013üóú\tøÿ\rë\n\u001aáôý\u0000ï)Ù\u0003ó\t\u0006ó)Ïþ\u0002\u0001\u0004\u0000ë\tøÿ\u0007é\u00131Ãø?æÛû\u0005ò\u0000û\u0002\u0005ë\"ã'Ò\u000füí\tøÿ\u0013û\u0011öñ\bð\u0001\u0004\u00034·ÿ\tû<ØÙ\u0007\tÿ\fóóõ\u000eì\u0001þ\u000bõø\u001eéú\u0006\u0016âûþ\u0001ô\u0007é\u00131Ãø?æÛû\u0005\u001fÝð\u000eï\u0007÷ú\u0003û\u0003+Ç\u0003\r\"Íþ\u000fæû\fû\u001fÕ\tìþò\u0000=Ëïþû\u000bøñ\u0012ñ\u0003\u000fï\u000bë\tñ\u000f\u0017á\u0005î\u000fí÷3Ùõ\u000b\u0000í\u0003û\u0007\u0002ð\u0007é\u00131Ãø?ãÙüùÿ\u001fÝ\u0000\u000b\u0002ò".getBytes("ISO-8859-1"), 0, bArr, 0, 1049);
            $$a = bArr;
            i10 = 23271;
        } else {
            byte[] bArr2 = new byte[1049];
            System.arraycopy("+#È/Êò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;É5\u0007é\u00131Ãø?êË\rþÿñ\u000bÿ\u0019Ùüùÿ\u001fÝ\u0000\u000b\u0002ò\u0007é\u00131À\tñ\u00057ÙØ\u0004ý\röì\u0001þ\u000bõø1Ïþ\u0002\u0001\u0004\u0000ë\tøÿ\u0007é\u00131¾\u0003ø?êÇ\u0003\r!Ë\rþÿññ\bð\u0001\u0004\u00034½úCêË\nû\u0006>Ì\u000fñý\bøÿ\u0007é\u00131Ãø?êÇ\u0003\r\"Íþ\u000fæ.Ùüùÿ\u001fÝ\u0000\u000b\u0002ò\u0001óô\u000bü;¹ø\u0004ý\rö=ãÙ\u001fæöüû÷3Ýë3Õ\tìþ%Û\fûýñ\u000b\u0002û\u001cÏ\u0007þññ\bð\u0001\u0004\u00034¶\u000b\u0002ìGÖë\u0002ì\u0000ï,Ûû\u0005ð-Ùõ\u0003\u0007ó\r\u0000ï/àüù\u0001\u001fÙõ\u000b\u0002û\u0001óô\u000bü;¹ø\u0004ý\rö=èÝë0Ûû\u0005ò\tý\u0004ú\u0000üù\u0001\u0001óô\u000bü;¹ø\u0004ý\rö=êßì\f\u001fÝë3Õ\tìþ%Û\fûýñ\u0000ï/Ò\tý àüù\u0001\u001fÙõø\t\t\u0013÷\u0015ö¸ýM¸\u0003óþ\bÿüööQ²\u0005ýðI\u0013ø\u0014ö\u0013ú\u0012ö\u0013ö\u0016öùûÙ+Ïþ)Í\u000fõø\"íí\u000fò\u0006ï\rñ\"ëò\u0006\u0007é\u00131À\tñ\u00057éÕ\tìþ%Û\fûýññ\bð\u0001\u0004\u00034Ëïþ@ëÏþ'Ùû\u000bÿó÷\fï ë\u0002û\u0013ß\u0000ñ\u0007é\u00131Ãø?èáë\u0011\u0016Ùüùÿ\u001fÝ\u0000\u000b\u0002òû\fû\u001eÝë\u0007é\u00131Ãø?êÇ\u0003\r\"Íþ\u000fæ(Øÿ\u0002ùÿ\u001fÝ\u0000\u000b\u0002òñ\bð\u0001\u0004\u00034½úCÙØ\u0004ý\rö(Õû\nö\u0006\u0000÷\u0000ï/Õ\tìþ%Û\fûýñÉ\u0001ë\u00110É\u0001ë\u00110ý÷\u0005ï\rùùäê\u0004ý\u0003û\u000b\fã\u000fïþ\tñ\u0000ï,\u0000\r÷ê\u0014ùøíþ\u000fæ\u0014òýõ\u000bë\tñ\u000f\u0017á\u0005î\u000fí÷'íë\n!×\u0005ö\u0006õøÿõûú\fò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;ìùá0Æ\u0014\r÷%¯Êò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;Ê4\u0007é\u00131Ãø?¸\u0005û\nùõ\u0003ú\tú\u0006\u0016âûþ\u0001ô\u0000ï\"Ü\u0001ý\tñüùò\u0000=Ëïþû\u000bøñ\u0012ñBÃùø\rñ\u0002\u000bó<ëùá0Ç\u0013\r÷%þ\u0000ï1Ýí\u0002\u0001õÿ\r\u0013íë\nñ\bð\u0001\u0004\u00034Ëïþ@ëÜí\tñ\u000bóù#êô\u000b\u0002û\u0000ï.Ýý\u0003ê\u0007ö\u001fèí\u0013\u0013óõ\u000e\u0014çò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;ìùá0Ç\u0013\r÷%þ\u0007é\u00131Ãø?æÛû\u0005\u0014Øÿ\u0002ùÿ\u001fÝ\u0000\u000b\u0002ò\u0000ñ\u0015ã\u0007ó\r\u0007é\u00131Ãø?ãø\bË\u0013üóú\tøÿ\rë\n\u001aáôý\u0000ï)Ù\u0003ó\t\u0006ó)Ïþ\u0002\u0001\u0004\u0000ë\tøÿ\u0007é\u00131Ãø?æÛû\u0005ò\u0000û\u0002\u0005ë\"ã'Ò\u000füí\tøÿ\u0013û\u0011öñ\bð\u0001\u0004\u00034·ÿ\tû<ØÙ\u0007\tÿ\fóóõ\u000eì\u0001þ\u000bõø\u001eéú\u0006\u0016âûþ\u0001ô\u0007é\u00131Ãø?æÛû\u0005\u001fÝð\u000eï\u0007÷ú\u0003û\u0003+Ç\u0003\r\"Íþ\u000fæû\fû\u001fÕ\tìþò\u0000=Ëïþû\u000bøñ\u0012ñ\u0003\u000fï\u000bë\tñ\u000f\u0017á\u0005î\u000fí÷3Ùõ\u000b\u0000í\u0003û\u0007\u0002ð\u0007é\u00131Ãø?ãÙüùÿ\u001fÝ\u0000\u000b\u0002ò".getBytes("ISO-8859-1"), 0, bArr2, 0, 1049);
            $$a = bArr2;
            i10 = 239;
        }
        $$b = i10;
    }

    public static int values(int i10) {
        char c10;
        int i11 = $11;
        int i12 = (i11 + 18) - 1;
        $10 = i12 % 128;
        if (i12 % 2 != 0) {
            c10 = '%';
        } else {
            c10 = 20;
        }
        if (c10 == 20) {
            Object obj = afErrorLogForExcManagerOnly;
            int i13 = ((i11 | 93) << 1) - (i11 ^ 93);
            $10 = i13 % 128;
            int i14 = i13 % 2;
            try {
                Object[] objArr = {Integer.valueOf(i10)};
                byte[] bArr = $$a;
                byte b9 = bArr[307];
                byte b10 = bArr[342];
                Class<?> cls = Class.forName($$c(b9, b10, (short) (b10 | 323)), true, (ClassLoader) getLevel);
                byte b11 = bArr[119];
                byte b12 = bArr[71];
                int intValue = ((Integer) cls.getMethod($$c(b11, b12, (short) ((b12 ^ Frame.OPCODE_BINARY_FRAME) | (b12 & Frame.OPCODE_BINARY_FRAME))), Integer.TYPE).invoke(obj, objArr)).intValue();
                int i15 = $11;
                int i16 = (i15 ^ 19) + ((i15 & 19) << 1);
                $10 = i16 % 128;
                int i17 = i16 % 2;
                return intValue;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        throw null;
    }

    public static Object AFInAppEventParameterName(int i10, char c10, int i11) {
        int i12 = $10 + 105;
        int i13 = i12 % 128;
        $11 = i13;
        int i14 = i12 % 2;
        Object obj = afErrorLogForExcManagerOnly;
        int i15 = ((i13 | 113) << 1) - (i13 ^ 113);
        $10 = i15 % 128;
        int i16 = i15 % 2;
        int i17 = i13 + 7;
        $10 = i17 % 128;
        int i18 = i17 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i10), Character.valueOf(c10), Integer.valueOf(i11)};
            byte[] bArr = $$a;
            byte b9 = bArr[307];
            byte b10 = bArr[342];
            Class<?> cls = Class.forName($$c(b9, b10, (short) ((b10 ^ 323) | (b10 & 323))), true, (ClassLoader) getLevel);
            String $$c = $$c((byte) (-bArr[254]), (byte) (-bArr[4]), (short) 679);
            Class<?> cls2 = Integer.TYPE;
            Object invoke = cls.getMethod($$c, cls2, Character.TYPE, cls2).invoke(obj, objArr);
            int i19 = ($10 + 64) - 1;
            $11 = i19 % 128;
            int i20 = i19 % 2;
            return invoke;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
