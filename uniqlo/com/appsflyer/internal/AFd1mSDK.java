package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFd1mSDK extends HashMap<String, Object> {
    private static int $10 = 0;
    private static int $11 = 1;
    private static long AFInAppEventParameterName = 0;
    private static char[] AFInAppEventType = null;
    private static int registerClient = 1;
    private static int valueOf;
    private final Context AFKeystoreWrapper;
    private final Map<String, Object> values;

    /* loaded from: classes.dex */
    public static class AFa1zSDK {
        public static byte[] AFInAppEventParameterName(@NonNull byte[] bArr) {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                bArr[i10] = (byte) (bArr[i10] ^ ((i10 % 2) + 42));
            }
            return bArr;
        }

        @NonNull
        public static byte[] values(@NonNull String str) {
            return str.getBytes(Charset.defaultCharset());
        }
    }

    static {
        boolean z10;
        AFInAppEventType();
        AndroidCharacter.getMirror('0');
        ViewConfiguration.getGlobalActionKeyTimeout();
        ViewConfiguration.getZoomControlsTimeout();
        int i10 = valueOf + 19;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
        } else {
            throw null;
        }
    }

    public AFd1mSDK(Map<String, Object> map, Context context) {
        this.values = map;
        this.AFKeystoreWrapper = context;
        put(AFInAppEventParameterName(), valueOf());
    }

    @NonNull
    private String AFInAppEventParameterName() {
        char c10;
        char c11;
        int i10 = registerClient + 95;
        valueOf = i10 % 128;
        int i11 = i10 % 2;
        try {
            String num = Integer.toString(Build.VERSION.SDK_INT);
            Map<String, Object> map = this.values;
            Object[] objArr = new Object[1];
            a(false, new int[]{0, 12, 0, 0}, "\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001", objArr);
            String obj = map.get(((String) objArr[0]).intern()).toString();
            Map<String, Object> map2 = this.values;
            Object[] objArr2 = new Object[1];
            b("퉹殴ꇀ￢㔋", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 47581, objArr2);
            String obj2 = map2.get(((String) objArr2[0]).intern()).toString();
            if (obj2 == null) {
                int i12 = registerClient + 113;
                valueOf = i12 % 128;
                int i13 = i12 % 2;
                Object[] objArr3 = new Object[1];
                b("퉕柷뤂\uf2b0Ӆ幵鎇┪", 46499 - TextUtils.indexOf("", "", 0), objArr3);
                obj2 = ((String) objArr3[0]).intern();
            }
            StringBuilder sb2 = new StringBuilder(obj);
            sb2.reverse();
            StringBuilder AFKeystoreWrapper = AFKeystoreWrapper(num, obj2, sb2.toString());
            int length = AFKeystoreWrapper.length();
            if (length > 4) {
                c10 = 'Z';
            } else {
                c10 = ']';
            }
            if (c10 != 'Z') {
                while (true) {
                    if (length < 4) {
                        c11 = 'b';
                    } else {
                        c11 = 'L';
                    }
                    if (c11 != 'b') {
                        break;
                    }
                    length++;
                    AFKeystoreWrapper.append('1');
                }
            } else {
                int i14 = registerClient + 125;
                valueOf = i14 % 128;
                int i15 = i14 % 2;
                AFKeystoreWrapper.delete(4, length);
            }
            Object[] objArr4 = new Object[1];
            b("퉰軃欇", 23741 - KeyEvent.getDeadChar(0, 0), objArr4);
            AFKeystoreWrapper.insert(0, ((String) objArr4[0]).intern());
            return AFKeystoreWrapper.toString();
        } catch (Exception e10) {
            Object[] objArr5 = new Object[1];
            a(true, new int[]{12, 40, 0, 8}, "\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001", objArr5);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e10);
            StringBuilder sb3 = new StringBuilder();
            Object[] objArr6 = new Object[1];
            b("퉽\u1ccd伜빒\ue8a2\udbecੱ畽Ᶎ阚션㎴拮괤鱰컌㤌栜媮藫\uf431✸ᇊ䀏덊\ufde4⳺Ἷ乫룈\ueb49\uda57҃矯\ua630酮쏓㈁絞꾔麹쥴", TextUtils.indexOf("", "", 0) + 52919, objArr6);
            sb3.append(((String) objArr6[0]).intern());
            sb3.append(e10);
            AFLogger.afRDLog(sb3.toString());
            Object[] objArr7 = new Object[1];
            a(true, new int[]{52, 7, 0, 7}, "\u0001\u0000\u0000\u0000\u0001\u0001\u0000", objArr7);
            return ((String) objArr7[0]).intern();
        }
    }

    public static void AFInAppEventType() {
        AFInAppEventType = new char[]{4590, 4541, 4540, 4535, 4528, 4533, 4535, 4530, 4525, 4532, 4537, 4528, 4588, 4486, 4576, 4506, 4539, 4530, 4536, 4509, 4506, 4528, 4528, 4526, 4501, 4498, 4529, 4534, 4507, 4509, 4539, 4534, 4507, 4509, 4532, 4533, 4528, 4532, 4535, 4533, 4535, 4535, 4536, 4509, 4508, 4538, 4534, 4532, 4539, 4541, 4509, 4498, 4546, 4583, 4583, 4583, 4497, 4539, 4534, 4543, 4373, 4371, 4376, 4374, 4368, 4365, 4362, 4383, 4457, 4370, 4364, 4375, 4376, 4457, 4489, 4467, 4464, 4465, 4466, 4465, 4515, 4390, 4392, 4392, 4412, 4375, 4379, 4376, 4415, 4414, 4372, 4413, 4353, 4377, 4375, 4377, 4353, 4390, 4594, 4487, 4485, 4481, 4482, 4487, 4484, 4536, 4527, 4532, 4542, 4543, 4535, 4481, 4488, 4499, 4541, 4445, 4447, 4445, 4446, 4521, 4482, 4536, 4440, 4512, 4447, 4440, 4446, 4542, 4480, 4517, 4447, 4443, 4446, 4512, 4514, 4488, 4468, 4469, 4468, 4477, 4472, 4519, 4373, 4589, 4536, 4530, 4539, 4506, 4506, 4485, 4536, 4526, 4531, 4508, 4508, 4533, 4524, 4526, 4526, 4584, 4537, 4532, 4528, 4539, 4500, 4588, 4495, 4494, 4494, 4494, 4495, 4494, 4494, 4494, 4501};
        AFInAppEventParameterName = 2876202008483560423L;
    }

    private static StringBuilder AFKeystoreWrapper(@NonNull String... strArr) {
        char c10;
        char c11;
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        int i10 = 0;
        while (i10 < 3) {
            arrayList.add(Integer.valueOf(strArr[i10].length()));
            i10++;
            int i11 = registerClient + 125;
            valueOf = i11 % 128;
            int i12 = i11 % 2;
        }
        Collections.sort(arrayList);
        int intValue = ((Integer) arrayList.get(0)).intValue();
        StringBuilder sb2 = new StringBuilder();
        int i13 = registerClient + 117;
        valueOf = i13 % 128;
        int i14 = i13 % 2;
        int i15 = 0;
        while (true) {
            if (i15 < intValue) {
                c10 = '*';
            } else {
                c10 = '#';
            }
            if (c10 != '#') {
                Integer num = null;
                for (int i16 = 0; i16 < 3; i16++) {
                    int i17 = valueOf + 103;
                    registerClient = i17 % 128;
                    if (i17 % 2 != 0) {
                        int charAt = strArr[i16].charAt(i15);
                        if (num == null) {
                            c11 = 'Y';
                        } else {
                            c11 = ':';
                        }
                        if (c11 != 'Y') {
                            charAt ^= num.intValue();
                        } else {
                            int i18 = registerClient + 65;
                            valueOf = i18 % 128;
                            int i19 = i18 % 2;
                        }
                        num = Integer.valueOf(charAt);
                    } else {
                        strArr[i16].charAt(i15);
                        throw null;
                    }
                }
                sb2.append(Integer.toHexString(num.intValue()));
                i15++;
            } else {
                return sb2;
            }
        }
    }

    private static void a(boolean z10, int[] iArr, String str, Object[] objArr) {
        char c10;
        int i10;
        boolean z11;
        char c11;
        char c12;
        char c13;
        int i11;
        char c14;
        char c15;
        String str2 = str;
        int i12 = $11;
        int i13 = i12 + 87;
        $10 = i13 % 128;
        int i14 = i13 % 2;
        byte[] bArr = str2;
        if (str2 != null) {
            int i15 = i12 + 121;
            $10 = i15 % 128;
            if (i15 % 2 != 0) {
                c15 = ' ';
            } else {
                c15 = 'U';
            }
            if (c15 != ' ') {
                byte[] bytes = str2.getBytes("ISO-8859-1");
                int i16 = $11 + 17;
                $10 = i16 % 128;
                int i17 = i16 % 2;
                bArr = bytes;
            } else {
                str2.getBytes("ISO-8859-1");
                throw null;
            }
        }
        byte[] bArr2 = bArr;
        AFj1dSDK aFj1dSDK = new AFj1dSDK();
        int i18 = iArr[0];
        boolean z12 = true;
        int i19 = iArr[1];
        int i20 = iArr[2];
        int i21 = iArr[3];
        char[] cArr = AFInAppEventType;
        if (cArr != null) {
            c10 = 25;
        } else {
            c10 = 2;
        }
        if (c10 != 2) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i22 = 0;
            while (true) {
                if (i22 < length) {
                    c14 = 'L';
                } else {
                    c14 = '0';
                }
                if (c14 == '0') {
                    break;
                }
                cArr2[i22] = (char) (cArr[i22] ^ (-6858333183171620386L));
                i22++;
                i21 = i21;
            }
            i10 = i21;
            cArr = cArr2;
        } else {
            i10 = i21;
        }
        char[] cArr3 = new char[i19];
        System.arraycopy(cArr, i18, cArr3, 0, i19);
        if (bArr2 != null) {
            char[] cArr4 = new char[i19];
            aFj1dSDK.valueOf = 0;
            char c16 = 0;
            while (true) {
                int i23 = aFj1dSDK.valueOf;
                if (i23 < i19) {
                    c12 = 20;
                } else {
                    c12 = 17;
                }
                if (c12 != 20) {
                    break;
                }
                if (bArr2[i23] == 1) {
                    c13 = '`';
                } else {
                    c13 = '-';
                }
                if (c13 != '`') {
                    cArr4[i23] = (char) ((cArr3[i23] * 2) - c16);
                    i11 = $10 + 29;
                    $11 = i11 % 128;
                } else {
                    cArr4[i23] = (char) (((cArr3[i23] * 2) + 1) - c16);
                    i11 = $11 + 79;
                    $10 = i11 % 128;
                }
                int i24 = i11 % 2;
                c16 = cArr4[i23];
                aFj1dSDK.valueOf = i23 + 1;
            }
            cArr3 = cArr4;
        }
        if (i10 > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            char[] cArr5 = new char[i19];
            System.arraycopy(cArr3, 0, cArr5, 0, i19);
            int i25 = i19 - i10;
            int i26 = i10;
            System.arraycopy(cArr5, 0, cArr3, i25, i26);
            System.arraycopy(cArr5, i26, cArr3, 0, i25);
        }
        if (z10) {
            c11 = 3;
        } else {
            c11 = '\'';
        }
        if (c11 != '\'') {
            char[] cArr6 = new char[i19];
            aFj1dSDK.valueOf = 0;
            while (true) {
                int i27 = aFj1dSDK.valueOf;
                if (i27 >= i19) {
                    break;
                }
                cArr6[i27] = cArr3[(i19 - i27) - 1];
                aFj1dSDK.valueOf = i27 + 1;
            }
            cArr3 = cArr6;
        }
        if (i20 <= 0) {
            z12 = false;
        }
        if (z12) {
            aFj1dSDK.valueOf = 0;
            int i28 = $11 + 3;
            $10 = i28 % 128;
            int i29 = i28 % 2;
            while (true) {
                int i30 = aFj1dSDK.valueOf;
                if (i30 >= i19) {
                    break;
                }
                cArr3[i30] = (char) (cArr3[i30] - iArr[2]);
                aFj1dSDK.valueOf = i30 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0023, code lost:
    
        r1 = r1 + 103;
        com.appsflyer.internal.AFd1mSDK.$11 = r1 % 128;
        r1 = r1 % 2;
        r11 = r11.toCharArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0020, code lost:
    
        if (r0 != true) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (r0 != true) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1, types: [char[]] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void b(String str, int i10, Object[] objArr) {
        boolean z10;
        boolean z11;
        int i11 = $11 + 25;
        int i12 = i11 % 128;
        $10 = i12;
        if (i11 % 2 != 0) {
            int i13 = 12 / 0;
            if (str != 0) {
                z11 = false;
            } else {
                z11 = true;
            }
        } else if (str != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        char[] cArr = (char[]) str;
        AFk1xSDK aFk1xSDK = new AFk1xSDK();
        aFk1xSDK.AFInAppEventType = i10;
        int length = cArr.length;
        long[] jArr = new long[length];
        aFk1xSDK.values = 0;
        while (true) {
            int i14 = aFk1xSDK.values;
            if (i14 >= cArr.length) {
                break;
            }
            int i15 = $11;
            int i16 = i15 + 23;
            $10 = i16 % 128;
            int i17 = i16 % 2;
            jArr[i14] = (cArr[i14] ^ (i14 * aFk1xSDK.AFInAppEventType)) ^ (AFInAppEventParameterName ^ (-6362143322652431876L));
            aFk1xSDK.values = i14 + 1;
            int i18 = i15 + 117;
            $10 = i18 % 128;
            int i19 = i18 % 2;
        }
        char[] cArr2 = new char[length];
        aFk1xSDK.values = 0;
        while (true) {
            int i20 = aFk1xSDK.values;
            if (i20 < cArr.length) {
                int i21 = $11;
                int i22 = i21 + 103;
                $10 = i22 % 128;
                int i23 = i22 % 2;
                cArr2[i20] = (char) jArr[i20];
                aFk1xSDK.values = i20 + 1;
                int i24 = i21 + 3;
                $10 = i24 % 128;
                int i25 = i24 % 2;
            } else {
                objArr[0] = new String(cArr2);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x027f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String valueOf() {
        String obj;
        char c10;
        int i10;
        int length;
        int i11;
        String hexString;
        boolean z10;
        try {
            Map<String, Object> map = this.values;
            Object[] objArr = new Object[1];
            a(false, new int[]{0, 12, 0, 0}, "\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001", objArr);
            String obj2 = map.get(((String) objArr[0]).intern()).toString();
            Map<String, Object> map2 = this.values;
            Object[] objArr2 = new Object[1];
            a(false, new int[]{59, 15, 97, 3}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000", objArr2);
            String obj3 = map2.get(((String) objArr2[0]).intern()).toString();
            Object[] objArr3 = new Object[1];
            a(true, new int[]{74, 6, 125, 6}, "\u0001\u0000\u0000\u0001\u0001\u0000", objArr3);
            String intern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            b("툶蒼習홊襥", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 22228, objArr4);
            String replaceAll = intern.replaceAll(((String) objArr4[0]).intern(), "");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(obj2);
            sb2.append(obj3);
            sb2.append(replaceAll);
            String AFInAppEventType2 = AFb1mSDK.AFInAppEventType(sb2.toString());
            StringBuilder sb3 = new StringBuilder("");
            sb3.append(AFInAppEventType2.substring(0, 16));
            obj = sb3.toString();
        } catch (Exception e10) {
            Object[] objArr5 = new Object[1];
            b("퉼퇵핹\u4b005쏺윸쪺츶춝\uf155\uf484\uf8feﱽ\ue3ed\ue75b\ueacf\uee00\uedba鄯钩頙龛茇蝧諡蹫跕넏듏렴뾨ꍛꚆꨌ깶귢兩", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 907, objArr5);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e10);
            StringBuilder sb4 = new StringBuilder();
            Object[] objArr6 = new Object[1];
            b("퉽盗鬨㱰䃊\ue51eี勇\uf716ᡠ벼섆橦躦팄瑖颬㵆䙚\ueaa9\u0ff9倊\uf4b3᧱ꉏ욋毬谄킀痫鸩⊀䞛\ue833ಙ凟飯Ὢꏁ쐩楼跀홃笴", 42157 - Color.alpha(0), objArr6);
            sb4.append(((String) objArr6[0]).intern());
            sb4.append(e10);
            AFLogger.afRDLog(sb4.toString());
            StringBuilder sb5 = new StringBuilder("");
            Object[] objArr7 = new Object[1];
            a(true, new int[]{80, 18, 149, 4}, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000", objArr7);
            sb5.append(((String) objArr7[0]).intern());
            obj = sb5.toString();
        }
        String str = obj;
        try {
            Context context = this.AFKeystoreWrapper;
            Object[] objArr8 = new Object[1];
            a(true, new int[]{98, 37, 21, 0}, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001", objArr8);
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter(((String) objArr8[0]).intern()));
            if (registerReceiver != null) {
                c10 = '$';
            } else {
                c10 = '6';
            }
            int i12 = -2700;
            if (c10 != '6') {
                Object[] objArr9 = new Object[1];
                b("퉯ѱ繨偆詂ﰢ혠ࠆ或哮軨", TextUtils.getTrimmedLength("") + 54799, objArr9);
                i12 = registerReceiver.getIntExtra(((String) objArr9[0]).intern(), -2700);
            }
            String str2 = this.AFKeystoreWrapper.getApplicationInfo().nativeLibraryDir;
            if (str2 != null) {
                int i13 = registerClient + 65;
                valueOf = i13 % 128;
                int i14 = i13 % 2;
                Object[] objArr10 = new Object[1];
                b("퉣쿖\ue9c7", 7670 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr10);
                if (str2.contains(((String) objArr10[0]).intern())) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    i10 = 1;
                    Context context2 = this.AFKeystoreWrapper;
                    Object[] objArr11 = new Object[1];
                    a(true, new int[]{135, 6, 58, 0}, "\u0000\u0001\u0000\u0001\u0001\u0000", objArr11);
                    int size = ((SensorManager) context2.getSystemService(((String) objArr11[0]).intern())).getSensorList(-1).size();
                    StringBuilder sb6 = new StringBuilder();
                    Object[] objArr12 = new Object[1];
                    b("퉹", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 47040, objArr12);
                    sb6.append(((String) objArr12[0]).intern());
                    sb6.append(i12);
                    Object[] objArr13 = new Object[1];
                    a(true, new int[]{141, 2, 83, 1}, null, objArr13);
                    sb6.append(((String) objArr13[0]).intern());
                    sb6.append(i10);
                    Object[] objArr14 = new Object[1];
                    b("툽耫", ExpandableListView.getPackedPositionType(0L) + 21059, objArr14);
                    sb6.append(((String) objArr14[0]).intern());
                    sb6.append(size);
                    Object[] objArr15 = new Object[1];
                    b("툽ۚ", 54449 - Gravity.getAbsoluteGravity(0, 0), objArr15);
                    sb6.append(((String) objArr15[0]).intern());
                    sb6.append(this.values.size());
                    String obj4 = sb6.toString();
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(str);
                    byte[] AFInAppEventParameterName2 = AFa1zSDK.AFInAppEventParameterName(AFa1zSDK.values(obj4));
                    StringBuilder sb8 = new StringBuilder();
                    length = AFInAppEventParameterName2.length;
                    for (i11 = 0; i11 < length; i11++) {
                        int i15 = registerClient + 83;
                        valueOf = i15 % 128;
                        if (i15 % 2 != 0) {
                            hexString = Integer.toHexString(AFInAppEventParameterName2[i11]);
                            if (hexString.length() == 1) {
                                hexString = "0".concat(hexString);
                                sb8.append(hexString);
                            } else {
                                sb8.append(hexString);
                            }
                        } else {
                            hexString = Integer.toHexString(AFInAppEventParameterName2[i11]);
                            if (hexString.length() != 1) {
                                sb8.append(hexString);
                            }
                            hexString = "0".concat(hexString);
                            sb8.append(hexString);
                        }
                    }
                    sb7.append(sb8.toString());
                    return sb7.toString();
                }
            }
            i10 = 0;
            Context context22 = this.AFKeystoreWrapper;
            Object[] objArr112 = new Object[1];
            a(true, new int[]{135, 6, 58, 0}, "\u0000\u0001\u0000\u0001\u0001\u0000", objArr112);
            int size2 = ((SensorManager) context22.getSystemService(((String) objArr112[0]).intern())).getSensorList(-1).size();
            StringBuilder sb62 = new StringBuilder();
            Object[] objArr122 = new Object[1];
            b("퉹", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 47040, objArr122);
            sb62.append(((String) objArr122[0]).intern());
            sb62.append(i12);
            Object[] objArr132 = new Object[1];
            a(true, new int[]{141, 2, 83, 1}, null, objArr132);
            sb62.append(((String) objArr132[0]).intern());
            sb62.append(i10);
            Object[] objArr142 = new Object[1];
            b("툽耫", ExpandableListView.getPackedPositionType(0L) + 21059, objArr142);
            sb62.append(((String) objArr142[0]).intern());
            sb62.append(size2);
            Object[] objArr152 = new Object[1];
            b("툽ۚ", 54449 - Gravity.getAbsoluteGravity(0, 0), objArr152);
            sb62.append(((String) objArr152[0]).intern());
            sb62.append(this.values.size());
            String obj42 = sb62.toString();
            StringBuilder sb72 = new StringBuilder();
            sb72.append(str);
            byte[] AFInAppEventParameterName22 = AFa1zSDK.AFInAppEventParameterName(AFa1zSDK.values(obj42));
            StringBuilder sb82 = new StringBuilder();
            length = AFInAppEventParameterName22.length;
            while (i11 < length) {
            }
            sb72.append(sb82.toString());
            return sb72.toString();
        } catch (Exception e11) {
            Object[] objArr16 = new Object[1];
            a(false, new int[]{143, 16, 0, 0}, "\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001", objArr16);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr16[0]).intern(), e11);
            StringBuilder sb9 = new StringBuilder();
            Object[] objArr17 = new Object[1];
            b("퉽盗鬨㱰䃊\ue51eี勇\uf716ᡠ벼섆橦躦팄瑖颬㵆䙚\ueaa9\u0ff9倊\uf4b3᧱ꉏ욋毬谄킀痫鸩⊀䞛\ue833ಙ凟飯Ὢꏁ쐩楼跀홃笴", TextUtils.getOffsetAfter("", 0) + 42157, objArr17);
            sb9.append(((String) objArr17[0]).intern());
            sb9.append(e11);
            AFLogger.afRDLog(sb9.toString());
            StringBuilder sb10 = new StringBuilder();
            sb10.append(str);
            Object[] objArr18 = new Object[1];
            a(true, new int[]{159, 16, 0, 0}, "\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000", objArr18);
            sb10.append(((String) objArr18[0]).intern());
            return sb10.toString();
        }
    }
}
