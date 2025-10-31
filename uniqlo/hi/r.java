package hi;

import java.util.HashMap;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: OneDimensionalCodeWriter.java */
/* loaded from: classes2.dex */
public abstract class r implements sh.o {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f15881a = Pattern.compile("[0-9]+");

    public static int a(boolean[] zArr, int i10, int[] iArr, boolean z10) {
        int i11 = 0;
        for (int i12 : iArr) {
            int i13 = 0;
            while (i13 < i12) {
                zArr[i10] = z10;
                i13++;
                i10++;
            }
            i11 += i12;
            z10 = !z10;
        }
        return i11;
    }

    public static void b(String str) {
        if (f15881a.matcher(str).matches()) {
        } else {
            throw new IllegalArgumentException("Input should only contain digits 0-9");
        }
    }

    public abstract boolean[] c(String str);

    public int d() {
        return 10;
    }

    @Override // sh.o
    public final zh.b e(String str, sh.a aVar, int i10, int i11, HashMap hashMap) {
        if (!str.isEmpty()) {
            if (i10 >= 0 && i11 >= 0) {
                Set f10 = f();
                if (f10 != null && !f10.contains(aVar)) {
                    throw new IllegalArgumentException("Can only encode " + f10 + ", but got " + aVar);
                }
                int d5 = d();
                if (hashMap != null) {
                    sh.d dVar = sh.d.MARGIN;
                    if (hashMap.containsKey(dVar)) {
                        d5 = Integer.parseInt(hashMap.get(dVar).toString());
                    }
                }
                boolean[] c10 = c(str);
                int length = c10.length;
                int i12 = d5 + length;
                int max = Math.max(i10, i12);
                int max2 = Math.max(1, i11);
                int i13 = max / i12;
                int i14 = (max - (length * i13)) / 2;
                zh.b bVar = new zh.b(max, max2);
                int i15 = 0;
                while (i15 < length) {
                    if (c10[i15]) {
                        bVar.i(i14, 0, i13, max2);
                    }
                    i15++;
                    i14 += i13;
                }
                return bVar;
            }
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i10 + 'x' + i11);
        }
        throw new IllegalArgumentException("Found empty contents");
    }

    public abstract Set f();
}
