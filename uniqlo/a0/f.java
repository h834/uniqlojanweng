package a0;

import an.w0;
import android.media.UnsupportedSchemeException;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import androidx.media3.exoplayer.drm.f;
import b3.q;
import com.google.android.gms.tasks.OnSuccessListener;
import d2.j;
import hr.h0;
import i2.b;
import java.util.Arrays;
import java.util.HashMap;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import mp.t;
import okhttp3.logging.HttpLoggingInterceptor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements q, j.a, HttpLoggingInterceptor.Logger, f.c, OnSuccessListener {
    public /* synthetic */ f() {
    }

    public static int d(boolean z10, int i10, int i11) {
        return (Boolean.hashCode(z10) + i10) * i11;
    }

    public static h0 e(tr.b bVar, String str) {
        h0 r10 = bVar.r(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(r10, str);
        return r10;
    }

    public static String g(String str, long j10) {
        return str + j10;
    }

    public static String h(String str, String str2) {
        return str + str2;
    }

    public static String i(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String j(String str, StringBuilder sb2) {
        return str + ((Object) sb2);
    }

    public static String k(StringBuilder sb2, int i10, String str) {
        sb2.append(i10);
        sb2.append(str);
        return sb2.toString();
    }

    public static String l(StringBuilder sb2, boolean z10, char c10) {
        sb2.append(z10);
        sb2.append(c10);
        return sb2.toString();
    }

    public static String m(StringBuilder sb2, boolean z10, String str) {
        sb2.append(z10);
        sb2.append(str);
        return sb2.toString();
    }

    public static String n(Object[] objArr, int i10, String str, String str2) {
        String format = String.format(str, Arrays.copyOf(objArr, i10));
        Intrinsics.checkNotNullExpressionValue(format, str2);
        return format;
    }

    public static StringBuilder o(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    public static void p(int i10, HashMap hashMap, String str, int i11, String str2, int i12, String str3, int i13, String str4) {
        hashMap.put(str, Integer.valueOf(i10));
        hashMap.put(str2, Integer.valueOf(i11));
        hashMap.put(str3, Integer.valueOf(i12));
        hashMap.put(str4, Integer.valueOf(i13));
    }

    public static void q(w0 w0Var, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(w0Var, str);
        w0Var.a(str2, str3);
        w0Var.a(str4, str5);
    }

    @Override // b3.q
    public b3.n[] a() {
        return new b3.n[]{new c3.a()};
    }

    @Override // androidx.media3.exoplayer.drm.f.c
    public androidx.media3.exoplayer.drm.f c(UUID uuid) {
        try {
            try {
                return new androidx.media3.exoplayer.drm.g(uuid);
            } catch (UnsupportedDrmException unused) {
                d2.k.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                return new androidx.media3.exoplayer.drm.d();
            }
        } catch (UnsupportedSchemeException e10) {
            throw new UnsupportedDrmException(e10);
        } catch (Exception e11) {
            throw new UnsupportedDrmException(e11);
        }
    }

    @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
    public void f(String m4) {
        Intrinsics.checkNotNullParameter(m4, "m");
        vt.a.f33658a.f("okhttp: %s", m4);
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        ((i2.b) obj).getClass();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        t.E("Starting InAppMessaging runtime with Installation ID " + ((String) obj));
    }

    public /* synthetic */ f(b.a aVar, float f10) {
    }
}
