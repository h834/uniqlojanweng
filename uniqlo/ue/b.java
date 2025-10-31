package ue;

import af.g0;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: CrashlyticsNativeComponentDeferredProxy.java */
/* loaded from: classes2.dex */
public final class b implements ue.a {

    /* renamed from: c, reason: collision with root package name */
    public static final a f32495c = new a();

    /* renamed from: a, reason: collision with root package name */
    public final fg.a<ue.a> f32496a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference<ue.a> f32497b = new AtomicReference<>(null);

    /* compiled from: CrashlyticsNativeComponentDeferredProxy.java */
    /* loaded from: classes2.dex */
    public static final class a implements e {
    }

    public b(fg.a<ue.a> aVar) {
        this.f32496a = aVar;
        aVar.a(new a1.d(this, 12));
    }

    @Override // ue.a
    @NonNull
    public final e a(@NonNull String str) {
        ue.a aVar = this.f32497b.get();
        if (aVar == null) {
            return f32495c;
        }
        return aVar.a(str);
    }

    @Override // ue.a
    public final boolean b() {
        ue.a aVar = this.f32497b.get();
        if (aVar != null && aVar.b()) {
            return true;
        }
        return false;
    }

    @Override // ue.a
    public final boolean c(@NonNull String str) {
        ue.a aVar = this.f32497b.get();
        if (aVar != null && aVar.c(str)) {
            return true;
        }
        return false;
    }

    @Override // ue.a
    public final void d(@NonNull String str, @NonNull String str2, long j10, @NonNull g0 g0Var) {
        String k10 = a0.a.k("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", k10, null);
        }
        this.f32496a.a(new se.c(str, str2, j10, g0Var));
    }
}
