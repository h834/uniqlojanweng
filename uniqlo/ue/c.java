package ue;

import android.util.Log;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ze.j;
import ze.l;
import zr.q;

/* compiled from: CrashlyticsRemoteConfigListener.kt */
/* loaded from: classes2.dex */
public final class c implements eh.f {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final l f32498a;

    public c(@NotNull l userMetadata) {
        Intrinsics.checkNotNullParameter(userMetadata, "userMetadata");
        this.f32498a = userMetadata;
    }

    @Override // eh.f
    public final void a(@NotNull eh.e rolloutsState) {
        String str;
        Intrinsics.checkNotNullParameter(rolloutsState, "rolloutsState");
        l lVar = this.f32498a;
        Set<eh.d> a10 = rolloutsState.a();
        Intrinsics.checkNotNullExpressionValue(a10, "rolloutsState.rolloutAssignments");
        ArrayList arrayList = new ArrayList(q.i(a10));
        for (eh.d dVar : a10) {
            String c10 = dVar.c();
            String a11 = dVar.a();
            String b9 = dVar.b();
            String e10 = dVar.e();
            long d5 = dVar.d();
            lf.d dVar2 = j.f38353a;
            if (b9.length() > 256) {
                str = b9.substring(0, 256);
            } else {
                str = b9;
            }
            arrayList.add(new ze.b(c10, a11, str, e10, d5));
        }
        synchronized (lVar.f38361f) {
            if (lVar.f38361f.b(arrayList)) {
                lVar.f38357b.f37514b.a(new l0.g(11, lVar, lVar.f38361f.a()));
            }
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Updated Crashlytics Rollout State", null);
        }
    }
}
