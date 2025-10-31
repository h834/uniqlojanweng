package l4;

import ag.x;
import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: ProfileTranscoder.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f22164a = {112, 114, 111, 0};

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f22165b = {112, 114, 109, 0};

    @NonNull
    public static byte[] a(@NonNull a[] aVarArr, @NonNull byte[] bArr) {
        int i10 = 0;
        int i11 = 0;
        for (a aVar : aVarArr) {
            i11 += (((((aVar.f22161g * 2) + 8) - 1) & (-8)) / 8) + (aVar.f22159e * 2) + b(aVar.f22155a, aVar.f22156b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + aVar.f22160f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i11);
        if (Arrays.equals(bArr, f.f22168c)) {
            int length = aVarArr.length;
            while (i10 < length) {
                a aVar2 = aVarArr[i10];
                l(byteArrayOutputStream, aVar2, b(aVar2.f22155a, aVar2.f22156b, bArr));
                n(byteArrayOutputStream, aVar2);
                k(byteArrayOutputStream, aVar2);
                m(byteArrayOutputStream, aVar2);
                i10++;
            }
        } else {
            for (a aVar3 : aVarArr) {
                l(byteArrayOutputStream, aVar3, b(aVar3.f22155a, aVar3.f22156b, bArr));
            }
            int length2 = aVarArr.length;
            while (i10 < length2) {
                a aVar4 = aVarArr[i10];
                n(byteArrayOutputStream, aVar4);
                k(byteArrayOutputStream, aVar4);
                m(byteArrayOutputStream, aVar4);
                i10++;
            }
        }
        if (byteArrayOutputStream.size() == i11) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i11);
    }

    @NonNull
    public static String b(@NonNull String str, @NonNull String str2, @NonNull byte[] bArr) {
        Object obj;
        byte[] bArr2 = f.f22170e;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f.f22169d;
        String str3 = "!";
        if (!equals && !Arrays.equals(bArr, bArr3)) {
            obj = "!";
        } else {
            obj = ":";
        }
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                str2 = str2.replace("!", ":");
            }
            return str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (!str2.contains("!") && !str2.contains(":")) {
            if (str2.endsWith(".apk")) {
                return str2;
            }
            StringBuilder o10 = a0.a.o(str);
            if (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) {
                str3 = ":";
            }
            return a0.a.n(o10, str3, str2);
        }
        if ("!".equals(obj)) {
            return str2.replace(":", "!");
        }
        if (":".equals(obj)) {
            str2 = str2.replace("!", ":");
        }
        return str2;
    }

    public static int c(int i10, int i11, int i12) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 4) {
                    return i11 + i12;
                }
                throw new IllegalStateException(x.f("Unexpected flag: ", i10));
            }
            return i11;
        }
        throw new IllegalStateException("HOT methods are not stored in the bitmap");
    }

    public static int[] d(@NonNull ByteArrayInputStream byteArrayInputStream, int i10) {
        int[] iArr = new int[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += b.e(byteArrayInputStream);
            iArr[i12] = i11;
        }
        return iArr;
    }

    @NonNull
    public static a[] e(@NonNull FileInputStream fileInputStream, @NonNull byte[] bArr, @NonNull byte[] bArr2, a[] aVarArr) {
        byte[] bArr3 = f.f22171f;
        if (Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(f.f22166a, bArr2)) {
                if (Arrays.equals(bArr, bArr3)) {
                    int d5 = (int) b.d(fileInputStream, 1);
                    byte[] c10 = b.c(fileInputStream, (int) b.d(fileInputStream, 4), (int) b.d(fileInputStream, 4));
                    if (fileInputStream.read() <= 0) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c10);
                        try {
                            a[] f10 = f(byteArrayInputStream, d5, aVarArr);
                            byteArrayInputStream.close();
                            return f10;
                        } catch (Throwable th2) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                    throw new IllegalStateException("Content found after the end of file");
                }
                throw new IllegalStateException("Unsupported meta version");
            }
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (Arrays.equals(bArr, f.f22172g)) {
            int e10 = b.e(fileInputStream);
            byte[] c11 = b.c(fileInputStream, (int) b.d(fileInputStream, 4), (int) b.d(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(c11);
                try {
                    a[] g4 = g(byteArrayInputStream2, bArr2, e10, aVarArr);
                    byteArrayInputStream2.close();
                    return g4;
                } catch (Throwable th4) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            }
            throw new IllegalStateException("Content found after the end of file");
        }
        throw new IllegalStateException("Unsupported meta version");
    }

    @NonNull
    public static a[] f(@NonNull ByteArrayInputStream byteArrayInputStream, int i10, a[] aVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new a[0];
        }
        if (i10 == aVarArr.length) {
            String[] strArr = new String[i10];
            int[] iArr = new int[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int e10 = b.e(byteArrayInputStream);
                iArr[i11] = b.e(byteArrayInputStream);
                strArr[i11] = new String(b.b(byteArrayInputStream, e10), StandardCharsets.UTF_8);
            }
            for (int i12 = 0; i12 < i10; i12++) {
                a aVar = aVarArr[i12];
                if (aVar.f22156b.equals(strArr[i12])) {
                    int i13 = iArr[i12];
                    aVar.f22159e = i13;
                    aVar.h = d(byteArrayInputStream, i13);
                } else {
                    throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
                }
            }
            return aVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    @NonNull
    public static a[] g(@NonNull ByteArrayInputStream byteArrayInputStream, @NonNull byte[] bArr, int i10, a[] aVarArr) {
        a aVar;
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new a[0];
        }
        if (i10 == aVarArr.length) {
            for (int i11 = 0; i11 < i10; i11++) {
                b.e(byteArrayInputStream);
                String str2 = new String(b.b(byteArrayInputStream, b.e(byteArrayInputStream)), StandardCharsets.UTF_8);
                long d5 = b.d(byteArrayInputStream, 4);
                int e10 = b.e(byteArrayInputStream);
                if (aVarArr.length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    if (indexOf > 0) {
                        str = str2.substring(indexOf + 1);
                    } else {
                        str = str2;
                    }
                    for (int i12 = 0; i12 < aVarArr.length; i12++) {
                        if (aVarArr[i12].f22156b.equals(str)) {
                            aVar = aVarArr[i12];
                            break;
                        }
                    }
                }
                aVar = null;
                if (aVar != null) {
                    aVar.f22158d = d5;
                    int[] d10 = d(byteArrayInputStream, e10);
                    if (Arrays.equals(bArr, f.f22170e)) {
                        aVar.f22159e = e10;
                        aVar.h = d10;
                    }
                } else {
                    throw new IllegalStateException("Missing profile key: ".concat(str2));
                }
            }
            return aVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    @NonNull
    public static a[] h(@NonNull FileInputStream fileInputStream, @NonNull byte[] bArr, @NonNull String str) {
        if (Arrays.equals(bArr, f.f22167b)) {
            int d5 = (int) b.d(fileInputStream, 1);
            byte[] c10 = b.c(fileInputStream, (int) b.d(fileInputStream, 4), (int) b.d(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c10);
                try {
                    a[] i10 = i(byteArrayInputStream, str, d5);
                    byteArrayInputStream.close();
                    return i10;
                } catch (Throwable th2) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
            throw new IllegalStateException("Content found after the end of file");
        }
        throw new IllegalStateException("Unsupported version");
    }

    @NonNull
    public static a[] i(@NonNull ByteArrayInputStream byteArrayInputStream, @NonNull String str, int i10) {
        TreeMap<Integer, Integer> treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new a[0];
        }
        a[] aVarArr = new a[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int e10 = b.e(byteArrayInputStream);
            int e11 = b.e(byteArrayInputStream);
            aVarArr[i11] = new a(str, new String(b.b(byteArrayInputStream, e10), StandardCharsets.UTF_8), b.d(byteArrayInputStream, 4), e11, (int) b.d(byteArrayInputStream, 4), (int) b.d(byteArrayInputStream, 4), new int[e11], new TreeMap());
        }
        for (int i12 = 0; i12 < i10; i12++) {
            a aVar = aVarArr[i12];
            int available = byteArrayInputStream.available() - aVar.f22160f;
            int i13 = 0;
            while (true) {
                int available2 = byteArrayInputStream.available();
                treeMap = aVar.f22162i;
                if (available2 <= available) {
                    break;
                }
                i13 += b.e(byteArrayInputStream);
                treeMap.put(Integer.valueOf(i13), 1);
                for (int e12 = b.e(byteArrayInputStream); e12 > 0; e12--) {
                    b.e(byteArrayInputStream);
                    int d5 = (int) b.d(byteArrayInputStream, 1);
                    if (d5 != 6 && d5 != 7) {
                        while (d5 > 0) {
                            b.d(byteArrayInputStream, 1);
                            for (int d10 = (int) b.d(byteArrayInputStream, 1); d10 > 0; d10--) {
                                b.e(byteArrayInputStream);
                            }
                            d5--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() == available) {
                aVar.h = d(byteArrayInputStream, aVar.f22159e);
                int i14 = aVar.f22161g;
                BitSet valueOf = BitSet.valueOf(b.b(byteArrayInputStream, ((((i14 * 2) + 8) - 1) & (-8)) / 8));
                for (int i15 = 0; i15 < i14; i15++) {
                    int i16 = 2;
                    if (!valueOf.get(c(2, i15, i14))) {
                        i16 = 0;
                    }
                    if (valueOf.get(c(4, i15, i14))) {
                        i16 |= 4;
                    }
                    if (i16 != 0) {
                        Integer num = treeMap.get(Integer.valueOf(i15));
                        if (num == null) {
                            num = 0;
                        }
                        treeMap.put(Integer.valueOf(i15), Integer.valueOf(i16 | num.intValue()));
                    }
                }
            } else {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
        }
        return aVarArr;
    }

    public static boolean j(@NonNull ByteArrayOutputStream byteArrayOutputStream, @NonNull byte[] bArr, @NonNull a[] aVarArr) {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f.f22166a;
        int i10 = 0;
        if (Arrays.equals(bArr, bArr2)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                b.g(byteArrayOutputStream2, aVarArr.length);
                int i11 = 2;
                int i12 = 2;
                for (a aVar : aVarArr) {
                    b.f(byteArrayOutputStream2, aVar.f22157c, 4);
                    b.f(byteArrayOutputStream2, aVar.f22158d, 4);
                    b.f(byteArrayOutputStream2, aVar.f22161g, 4);
                    String b9 = b(aVar.f22155a, aVar.f22156b, bArr2);
                    int length2 = b9.getBytes(StandardCharsets.UTF_8).length;
                    b.g(byteArrayOutputStream2, length2);
                    i12 = i12 + 4 + 4 + 4 + 2 + (length2 * 1);
                    byteArrayOutputStream2.write(b9.getBytes(StandardCharsets.UTF_8));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i12 == byteArray.length) {
                    g gVar = new g(c.DEX_FILES, byteArray, false);
                    byteArrayOutputStream2.close();
                    arrayList2.add(gVar);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    int i13 = 0;
                    for (int i14 = 0; i14 < aVarArr.length; i14++) {
                        try {
                            a aVar2 = aVarArr[i14];
                            b.g(byteArrayOutputStream3, i14);
                            b.g(byteArrayOutputStream3, aVar2.f22159e);
                            i13 = i13 + 2 + 2 + (aVar2.f22159e * 2);
                            k(byteArrayOutputStream3, aVar2);
                        } finally {
                        }
                    }
                    byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                    if (i13 == byteArray2.length) {
                        g gVar2 = new g(c.CLASSES, byteArray2, true);
                        byteArrayOutputStream3.close();
                        arrayList2.add(gVar2);
                        byteArrayOutputStream3 = new ByteArrayOutputStream();
                        int i15 = 0;
                        int i16 = 0;
                        while (i15 < aVarArr.length) {
                            try {
                                a aVar3 = aVarArr[i15];
                                Iterator<Map.Entry<Integer, Integer>> it = aVar3.f22162i.entrySet().iterator();
                                int i17 = i10;
                                while (it.hasNext()) {
                                    i17 |= it.next().getValue().intValue();
                                }
                                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                try {
                                    m(byteArrayOutputStream4, aVar3);
                                    byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                                    byteArrayOutputStream4.close();
                                    byteArrayOutputStream4 = new ByteArrayOutputStream();
                                    try {
                                        n(byteArrayOutputStream4, aVar3);
                                        byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                                        byteArrayOutputStream4.close();
                                        b.g(byteArrayOutputStream3, i15);
                                        int length3 = byteArray3.length + i11 + byteArray4.length;
                                        int i18 = i16 + 2 + 4;
                                        ArrayList arrayList4 = arrayList3;
                                        b.f(byteArrayOutputStream3, length3, 4);
                                        b.g(byteArrayOutputStream3, i17);
                                        byteArrayOutputStream3.write(byteArray3);
                                        byteArrayOutputStream3.write(byteArray4);
                                        i16 = i18 + length3;
                                        i15++;
                                        arrayList3 = arrayList4;
                                        i10 = 0;
                                        i11 = 2;
                                    } finally {
                                    }
                                } finally {
                                }
                            } finally {
                            }
                        }
                        ArrayList arrayList5 = arrayList3;
                        byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
                        if (i16 == byteArray5.length) {
                            g gVar3 = new g(c.METHODS, byteArray5, true);
                            byteArrayOutputStream3.close();
                            arrayList2.add(gVar3);
                            long j10 = 4;
                            long size = j10 + j10 + 4 + (arrayList2.size() * 16);
                            b.f(byteArrayOutputStream, arrayList2.size(), 4);
                            int i19 = 0;
                            while (i19 < arrayList2.size()) {
                                g gVar4 = (g) arrayList2.get(i19);
                                b.f(byteArrayOutputStream, gVar4.f22173a.getValue(), 4);
                                b.f(byteArrayOutputStream, size, 4);
                                boolean z10 = gVar4.f22175c;
                                byte[] bArr3 = gVar4.f22174b;
                                if (z10) {
                                    long length4 = bArr3.length;
                                    byte[] a10 = b.a(bArr3);
                                    arrayList = arrayList5;
                                    arrayList.add(a10);
                                    b.f(byteArrayOutputStream, a10.length, 4);
                                    b.f(byteArrayOutputStream, length4, 4);
                                    length = a10.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr3);
                                    b.f(byteArrayOutputStream, bArr3.length, 4);
                                    b.f(byteArrayOutputStream, 0L, 4);
                                    length = bArr3.length;
                                }
                                size += length;
                                i19++;
                                arrayList5 = arrayList;
                            }
                            ArrayList arrayList6 = arrayList5;
                            for (int i20 = 0; i20 < arrayList6.size(); i20++) {
                                byteArrayOutputStream.write((byte[]) arrayList6.get(i20));
                            }
                            return true;
                        }
                        throw new IllegalStateException("Expected size " + i16 + ", does not match actual size " + byteArray5.length);
                    }
                    throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray2.length);
                }
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray.length);
            } finally {
                try {
                    byteArrayOutputStream2.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
        }
        byte[] bArr4 = f.f22167b;
        if (Arrays.equals(bArr, bArr4)) {
            byte[] a11 = a(aVarArr, bArr4);
            b.f(byteArrayOutputStream, aVarArr.length, 1);
            b.f(byteArrayOutputStream, a11.length, 4);
            byte[] a12 = b.a(a11);
            b.f(byteArrayOutputStream, a12.length, 4);
            byteArrayOutputStream.write(a12);
            return true;
        }
        byte[] bArr5 = f.f22169d;
        if (Arrays.equals(bArr, bArr5)) {
            b.f(byteArrayOutputStream, aVarArr.length, 1);
            for (a aVar4 : aVarArr) {
                int size2 = aVar4.f22162i.size() * 4;
                String b10 = b(aVar4.f22155a, aVar4.f22156b, bArr5);
                b.g(byteArrayOutputStream, b10.getBytes(StandardCharsets.UTF_8).length);
                b.g(byteArrayOutputStream, aVar4.h.length);
                b.f(byteArrayOutputStream, size2, 4);
                b.f(byteArrayOutputStream, aVar4.f22157c, 4);
                byteArrayOutputStream.write(b10.getBytes(StandardCharsets.UTF_8));
                Iterator<Integer> it2 = aVar4.f22162i.keySet().iterator();
                while (it2.hasNext()) {
                    b.g(byteArrayOutputStream, it2.next().intValue());
                    b.g(byteArrayOutputStream, 0);
                }
                for (int i21 : aVar4.h) {
                    b.g(byteArrayOutputStream, i21);
                }
            }
            return true;
        }
        byte[] bArr6 = f.f22168c;
        if (Arrays.equals(bArr, bArr6)) {
            byte[] a13 = a(aVarArr, bArr6);
            b.f(byteArrayOutputStream, aVarArr.length, 1);
            b.f(byteArrayOutputStream, a13.length, 4);
            byte[] a14 = b.a(a13);
            b.f(byteArrayOutputStream, a14.length, 4);
            byteArrayOutputStream.write(a14);
            return true;
        }
        byte[] bArr7 = f.f22170e;
        if (Arrays.equals(bArr, bArr7)) {
            b.g(byteArrayOutputStream, aVarArr.length);
            for (a aVar5 : aVarArr) {
                String b11 = b(aVar5.f22155a, aVar5.f22156b, bArr7);
                b.g(byteArrayOutputStream, b11.getBytes(StandardCharsets.UTF_8).length);
                TreeMap<Integer, Integer> treeMap = aVar5.f22162i;
                b.g(byteArrayOutputStream, treeMap.size());
                b.g(byteArrayOutputStream, aVar5.h.length);
                b.f(byteArrayOutputStream, aVar5.f22157c, 4);
                byteArrayOutputStream.write(b11.getBytes(StandardCharsets.UTF_8));
                Iterator<Integer> it3 = treeMap.keySet().iterator();
                while (it3.hasNext()) {
                    b.g(byteArrayOutputStream, it3.next().intValue());
                }
                for (int i22 : aVar5.h) {
                    b.g(byteArrayOutputStream, i22);
                }
            }
            return true;
        }
        return false;
    }

    public static void k(@NonNull ByteArrayOutputStream byteArrayOutputStream, @NonNull a aVar) {
        int i10 = 0;
        for (int i11 : aVar.h) {
            Integer valueOf = Integer.valueOf(i11);
            b.g(byteArrayOutputStream, valueOf.intValue() - i10);
            i10 = valueOf.intValue();
        }
    }

    public static void l(@NonNull ByteArrayOutputStream byteArrayOutputStream, @NonNull a aVar, @NonNull String str) {
        b.g(byteArrayOutputStream, str.getBytes(StandardCharsets.UTF_8).length);
        b.g(byteArrayOutputStream, aVar.f22159e);
        b.f(byteArrayOutputStream, aVar.f22160f, 4);
        b.f(byteArrayOutputStream, aVar.f22157c, 4);
        b.f(byteArrayOutputStream, aVar.f22161g, 4);
        byteArrayOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
    }

    public static void m(@NonNull ByteArrayOutputStream byteArrayOutputStream, @NonNull a aVar) {
        byte[] bArr = new byte[((((aVar.f22161g * 2) + 8) - 1) & (-8)) / 8];
        for (Map.Entry<Integer, Integer> entry : aVar.f22162i.entrySet()) {
            int intValue = entry.getKey().intValue();
            int intValue2 = entry.getValue().intValue();
            int i10 = intValue2 & 2;
            int i11 = aVar.f22161g;
            if (i10 != 0) {
                int c10 = c(2, intValue, i11);
                int i12 = c10 / 8;
                bArr[i12] = (byte) ((1 << (c10 % 8)) | bArr[i12]);
            }
            if ((intValue2 & 4) != 0) {
                int c11 = c(4, intValue, i11);
                int i13 = c11 / 8;
                bArr[i13] = (byte) ((1 << (c11 % 8)) | bArr[i13]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void n(@NonNull ByteArrayOutputStream byteArrayOutputStream, @NonNull a aVar) {
        int i10 = 0;
        for (Map.Entry<Integer, Integer> entry : aVar.f22162i.entrySet()) {
            int intValue = entry.getKey().intValue();
            if ((entry.getValue().intValue() & 1) != 0) {
                b.g(byteArrayOutputStream, intValue - i10);
                b.g(byteArrayOutputStream, 0);
                i10 = intValue;
            }
        }
    }
}
