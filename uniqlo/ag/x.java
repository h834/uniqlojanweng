package ag;

import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import d2.j;
import i2.b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class x implements fq.b, j.a, androidx.media3.exoplayer.mediacodec.e, wd.f {
    public /* synthetic */ x() {
    }

    public static int b(float f10, int i10, int i11) {
        return (Float.hashCode(f10) + i10) * i11;
    }

    public static int c(int i10, int i11, int i12) {
        return (Integer.hashCode(i10) + i11) * i12;
    }

    public static dr.j d(ir.f fVar, String str) {
        dr.j jVar = new dr.j(fVar);
        Intrinsics.checkNotNullExpressionValue(jVar, str);
        return jVar;
    }

    public static hr.h0 e(hr.l lVar, String str) {
        hr.h0 r10 = lVar.r(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(r10, str);
        return r10;
    }

    public static String f(String str, int i10) {
        return str + i10;
    }

    public static String g(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String h(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String i(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String j(StringBuilder sb2, List list, char c10) {
        sb2.append(list);
        sb2.append(c10);
        return sb2.toString();
    }

    public static /* synthetic */ void k(Object obj) {
        if (obj == null) {
        } else {
            throw new ClassCastException();
        }
    }

    public static void l(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, str2);
        Intrinsics.checkNotNullParameter(str3, str4);
        Intrinsics.checkNotNullParameter(str5, str6);
    }

    public static void m(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.e
    public List a(String str, boolean z10, boolean z11) {
        return MediaCodecUtil.e(str, z10, z11);
    }

    @Override // fq.b
    public void accept(Object obj) {
        mp.t.F("Cache read error: " + ((Throwable) obj).getMessage());
    }

    @Override // wd.f
    public Object apply(Object obj) {
        return (s3.j) obj;
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        ((i2.b) obj).getClass();
    }

    public /* synthetic */ x(b.a aVar, String str, long j10, long j11) {
    }
}
