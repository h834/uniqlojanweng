package a0;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.fragment.app.h0;
import b3.q;
import d2.j;
import hr.f0;
import i2.b;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import kj.p6;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import zr.z;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements q, j.a, HttpLoggingInterceptor.Logger, yq.b, yq.j {
    public /* synthetic */ a() {
    }

    public static int c(int i10, float f10) {
        return os.b.a(TypedValue.applyDimension(i10, f10, Resources.getSystem().getDisplayMetrics()));
    }

    public static int d(String str, int i10, int i11) {
        return (str.hashCode() + i10) * i11;
    }

    public static androidx.fragment.app.a e(h0 h0Var, h0 h0Var2) {
        h0Var.getClass();
        return new androidx.fragment.app.a(h0Var2);
    }

    public static hr.h0 g(hr.j jVar, String str) {
        hr.h0 r10 = jVar.r(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(r10, str);
        return r10;
    }

    public static hr.h0 h(f0 f0Var, String str) {
        hr.h0 r10 = f0Var.r(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(r10, str);
        return r10;
    }

    public static Object i(p6 p6Var, String str, OkHttpClient okHttpClient, String str2, String str3, String str4, OkHttpClient okHttpClient2, String str5, Class cls) {
        Intrinsics.checkNotNullParameter(p6Var, str);
        Intrinsics.checkNotNullParameter(okHttpClient, str2);
        Intrinsics.checkNotNullParameter(str3, str4);
        return p6Var.a(okHttpClient2, str5).b(cls);
    }

    public static String j(String str, int i10, String str2, int i11) {
        return str + i10 + str2 + i11;
    }

    public static String k(String str, String str2) {
        return str + str2;
    }

    public static String l(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String m(StringBuilder sb2, Integer num, char c10) {
        sb2.append(num);
        sb2.append(c10);
        return sb2.toString();
    }

    public static String n(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    public static StringBuilder o(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        return sb2;
    }

    public static UnsupportedOperationException p(List list, String str, String str2) {
        Intrinsics.checkNotNullParameter(list, str);
        return new UnsupportedOperationException(str2);
    }

    public static /* synthetic */ Iterator q() {
        try {
            return Arrays.asList(new xs.b()).iterator();
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }

    public static void r(SharedPreferences sharedPreferences, String str, String str2) {
        sharedPreferences.edit().putString(str, str2).apply();
    }

    public static void s(com.google.firebase.perf.util.k kVar, sg.c cVar, sg.c cVar2) {
        cVar.o(kVar.a());
        ug.h.c(cVar2);
    }

    public static void t(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(str, str2);
        Intrinsics.checkNotNullParameter(str3, str4);
        Intrinsics.checkNotNullParameter(str5, str6);
        Intrinsics.checkNotNullParameter(str7, str8);
    }

    public static /* synthetic */ Iterator u() {
        try {
            return Arrays.asList(new xs.a()).iterator();
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }

    @Override // b3.q
    public b3.n[] a() {
        return new b3.n[0];
    }

    @Override // yq.j
    public Object apply(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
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

    public /* synthetic */ a(int i10, long j10, b.a aVar) {
    }

    @Override // yq.b
    public Object apply(Object obj, Object obj2) {
        String str;
        int intValue = ((Integer) obj).intValue();
        List gender = (List) obj2;
        Intrinsics.checkNotNullParameter(gender, "gender");
        em.d dVar = (em.d) z.w(intValue, gender);
        return (dVar == null || (str = dVar.f13289f) == null) ? "woman" : str;
    }
}
