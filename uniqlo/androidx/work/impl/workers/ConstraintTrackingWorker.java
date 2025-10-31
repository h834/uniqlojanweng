package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.appcompat.widget.d1;
import androidx.work.WorkerParameters;
import androidx.work.d;
import g5.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import l5.b;
import org.jetbrains.annotations.NotNull;
import p5.s;
import r5.c;
import t5.a;

/* compiled from: ConstraintTrackingWorker.kt */
@Metadata
/* loaded from: classes.dex */
public final class ConstraintTrackingWorker extends d implements l5.d {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final WorkerParameters f6092e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final Object f6093f;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f6094i;

    /* renamed from: p, reason: collision with root package name */
    public final c<d.a> f6095p;

    /* renamed from: q, reason: collision with root package name */
    public d f6096q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(@NotNull Context appContext, @NotNull WorkerParameters workerParameters) {
        super(appContext, workerParameters);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        this.f6092e = workerParameters;
        this.f6093f = new Object();
        this.f6095p = new c<>();
    }

    @Override // l5.d
    public final void b(@NotNull s workSpec, @NotNull b state) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        Intrinsics.checkNotNullParameter(state, "state");
        l.d().a(a.f31533a, "Constraints changed for " + workSpec);
        if (state instanceof b.C0287b) {
            synchronized (this.f6093f) {
                this.f6094i = true;
                Unit unit = Unit.f21786a;
            }
        }
    }

    @Override // androidx.work.d
    public final void c() {
        boolean z10;
        d dVar = this.f6096q;
        if (dVar != null) {
            int i10 = 0;
            if (dVar.f5995c != -256) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (Build.VERSION.SDK_INT >= 31) {
                    i10 = this.f5995c;
                }
                dVar.e(i10);
            }
        }
    }

    @Override // androidx.work.d
    @NotNull
    public final c d() {
        this.f5994b.f5971c.execute(new d1(this, 12));
        c<d.a> future = this.f6095p;
        Intrinsics.checkNotNullExpressionValue(future, "future");
        return future;
    }
}
