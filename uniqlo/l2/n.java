package l2;

import java.util.Locale;

/* compiled from: UrlTemplate.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String[] f22136a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f22137b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f22138c;

    /* renamed from: d, reason: collision with root package name */
    public final int f22139d;

    public n(String[] strArr, int[] iArr, String[] strArr2, int i10) {
        this.f22136a = strArr;
        this.f22137b = iArr;
        this.f22138c = strArr2;
        this.f22139d = i10;
    }

    public final String a(String str, long j10, long j11, int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (true) {
            String[] strArr = this.f22136a;
            int i12 = this.f22139d;
            if (i11 < i12) {
                sb2.append(strArr[i11]);
                int i13 = this.f22137b[i11];
                if (i13 == 1) {
                    sb2.append(str);
                } else {
                    String[] strArr2 = this.f22138c;
                    if (i13 == 2) {
                        sb2.append(String.format(Locale.US, strArr2[i11], Long.valueOf(j10)));
                    } else if (i13 == 3) {
                        sb2.append(String.format(Locale.US, strArr2[i11], Integer.valueOf(i10)));
                    } else if (i13 == 4) {
                        sb2.append(String.format(Locale.US, strArr2[i11], Long.valueOf(j11)));
                    }
                }
                i11++;
            } else {
                sb2.append(strArr[i12]);
                return sb2.toString();
            }
        }
    }
}
