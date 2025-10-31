package androidx.activity;

import android.content.SharedPreferences;
import android.net.Uri;
import com.fastretailing.data.common.entity.SPAResponseT;
import d2.j;
import hr.a0;
import i2.b;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.logging.HttpLoggingInterceptor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements j.a, HttpLoggingInterceptor.Logger, yq.j {
    public /* synthetic */ b() {
    }

    public static float a(float f10, float f11, float f12, float f13) {
        return ((f10 - f11) * f12) + f13;
    }

    public static a0 b(tr.b bVar, tr.b bVar2, String str) {
        bVar.getClass();
        a0 a0Var = new a0(bVar2);
        Intrinsics.checkNotNullExpressionValue(a0Var, str);
        return a0Var;
    }

    public static String c(String str, int i10, String str2) {
        return str + i10 + str2;
    }

    public static String d(String str, Uri uri) {
        return str + uri;
    }

    public static String e(String str, Throwable th2) {
        return str + th2;
    }

    public static String g(StringBuilder sb2, int i10, char c10) {
        sb2.append(i10);
        sb2.append(c10);
        return sb2.toString();
    }

    public static String h(StringBuilder sb2, String str, char c10) {
        sb2.append(str);
        sb2.append(c10);
        return sb2.toString();
    }

    public static String i(StringBuilder sb2, List list, String str) {
        sb2.append(list);
        sb2.append(str);
        return sb2.toString();
    }

    public static StringBuilder j(String str, int i10, String str2, int i11, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        sb2.append(i11);
        sb2.append(str3);
        return sb2;
    }

    public static Map k(HashMap hashMap) {
        return Collections.unmodifiableMap(new HashMap(hashMap));
    }

    public static tr.b l(String str) {
        tr.b bVar = new tr.b();
        Intrinsics.checkNotNullExpressionValue(bVar, str);
        return bVar;
    }

    public static void m(SharedPreferences sharedPreferences, String str, boolean z10) {
        sharedPreferences.edit().putBoolean(str, z10).apply();
    }

    public static void n(String str, int i10, String str2) {
        d2.k.f(str2, str + i10);
    }

    @Override // yq.j
    public Object apply(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new SPAResponseT(null, null);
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

    public /* synthetic */ b(int i10, b.a aVar, boolean z10) {
    }
}
