package b3;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DolbyVisionConfig.java */
/* loaded from: classes.dex */
public final class k implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final String f6519a;

    public /* synthetic */ k(String str) {
        this.f6519a = str;
    }

    public static k a(d2.q qVar) {
        String str;
        qVar.H(2);
        int v4 = qVar.v();
        int i10 = v4 >> 1;
        int v10 = ((qVar.v() >> 3) & 31) | ((v4 & 1) << 5);
        if (i10 != 4 && i10 != 5 && i10 != 7) {
            if (i10 == 8) {
                str = "hev1";
            } else if (i10 == 9) {
                str = "avc3";
            } else {
                return null;
            }
        } else {
            str = "dvhe";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        String str2 = ".0";
        sb2.append(".0");
        sb2.append(i10);
        if (v10 >= 10) {
            str2 = ".";
        }
        sb2.append(str2);
        sb2.append(v10);
        return new k(sb2.toString());
    }

    @Override // yq.k
    public boolean test(Object obj) {
        return Intrinsics.a(((Pair) obj).f21784a, this.f6519a);
    }
}
