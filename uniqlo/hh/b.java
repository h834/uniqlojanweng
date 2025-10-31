package hh;

import android.content.Context;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocalOverrideSettings.kt */
/* loaded from: classes2.dex */
public final class b implements j {

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f15786a;

    public b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.f15786a = bundle == null ? Bundle.EMPTY : bundle;
    }

    @Override // hh.j
    public final Object a(@NotNull cs.a<? super Unit> aVar) {
        return Unit.f21786a;
    }

    @Override // hh.j
    public final Boolean b() {
        Bundle bundle = this.f15786a;
        if (bundle.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(bundle.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    @Override // hh.j
    public final kotlin.time.a c() {
        Bundle bundle = this.f15786a;
        if (bundle.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return new kotlin.time.a(kotlin.time.b.a(bundle.getInt("firebase_sessions_sessions_restart_timeout"), vs.b.SECONDS));
        }
        return null;
    }

    @Override // hh.j
    public final Double d() {
        Bundle bundle = this.f15786a;
        if (bundle.containsKey("firebase_sessions_sampling_rate")) {
            return Double.valueOf(bundle.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }
}
