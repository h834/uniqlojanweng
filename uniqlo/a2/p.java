package a2;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.p0;
import androidx.lifecycle.r0;
import d2.j;
import hr.a0;
import hr.h0;
import i2.b;
import i2.c0;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.logging.HttpLoggingInterceptor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class p implements wd.f, j.a, HttpLoggingInterceptor.Logger {
    public /* synthetic */ p() {
    }

    public static int a(int i10, int i11, int i12, int i13) {
        return ((i10 * i11) / i12) + i13;
    }

    public static int b(long j10, int i10, int i11) {
        return (Long.hashCode(j10) + i10) * i11;
    }

    public static int c(List list, int i10, int i11) {
        return (list.hashCode() + i10) * i11;
    }

    public static p0 d(Fragment fragment, String str, Fragment fragment2, r0.b bVar, Class cls) {
        Intrinsics.checkNotNullExpressionValue(fragment, str);
        return new r0(fragment2, bVar).a(cls);
    }

    public static p0 e(v vVar, String str, v vVar2, r0.b bVar, Class cls) {
        Intrinsics.checkNotNullExpressionValue(vVar, str);
        return new r0(vVar2, bVar).a(cls);
    }

    public static a0 g(tr.a aVar, tr.a aVar2, String str) {
        aVar.getClass();
        a0 a0Var = new a0(aVar2);
        Intrinsics.checkNotNullExpressionValue(a0Var, str);
        return a0Var;
    }

    public static h0 h(a0 a0Var, String str) {
        h0 r10 = a0Var.r(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(r10, str);
        return r10;
    }

    public static String i(String str, Object obj) {
        return str + obj;
    }

    public static String j(StringBuilder sb2, long j10, String str) {
        sb2.append(j10);
        sb2.append(str);
        return sb2.toString();
    }

    public static String k(Locale locale, String str, String str2, Locale locale2, String str3) {
        Intrinsics.checkNotNullExpressionValue(locale, str);
        String lowerCase = str2.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase, str3);
        return lowerCase;
    }

    public static StringBuilder l(String str, int i10, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder m(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder n(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    public static HashMap o(Class cls, mf.a aVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, aVar);
        return hashMap;
    }

    public static void p(String str, String str2, String str3) {
        d2.k.f(str3, str + str2);
    }

    public static void q(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
    }

    @Override // wd.f
    public Object apply(Object obj) {
        return new c0((d2.b) obj);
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

    public /* synthetic */ p(int i10, long j10, b.a aVar) {
    }
}
