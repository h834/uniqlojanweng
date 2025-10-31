package k4;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r0.k;
import ws.m;

/* compiled from: MeasurementManager.kt */
/* loaded from: classes.dex */
public abstract class e {

    /* compiled from: MeasurementManager.kt */
    /* loaded from: classes.dex */
    public static final class a extends e {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final MeasurementManager f20590a;

        public a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService((Class<Object>) MeasurementManager.class);
            Intrinsics.checkNotNullExpressionValue(systemService, "context.getSystemService…:class.java\n            )");
            MeasurementManager mMeasurementManager = (MeasurementManager) systemService;
            Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
            this.f20590a = mMeasurementManager;
        }

        @Override // k4.e
        public Object a(@NotNull k4.a aVar, @NotNull cs.a<? super Unit> aVar2) {
            new m(1, ds.b.c(aVar2)).t();
            new DeletionRequest.Builder();
            throw null;
        }

        @Override // k4.e
        public Object b(@NotNull cs.a<? super Integer> aVar) {
            m mVar = new m(1, ds.b.c(aVar));
            mVar.t();
            this.f20590a.getMeasurementApiStatus(new b(0), k.a(mVar));
            Object s10 = mVar.s();
            if (s10 == ds.c.d()) {
                es.f.a(aVar);
            }
            return s10;
        }

        @Override // k4.e
        public Object c(@NotNull Uri uri, InputEvent inputEvent, @NotNull cs.a<? super Unit> aVar) {
            m mVar = new m(1, ds.b.c(aVar));
            mVar.t();
            final int i10 = 0;
            this.f20590a.registerSource(uri, inputEvent, new Executor() { // from class: k4.d
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    switch (i10) {
                        case 0:
                            runnable.run();
                            return;
                        default:
                            runnable.run();
                            return;
                    }
                }
            }, k.a(mVar));
            Object s10 = mVar.s();
            if (s10 == ds.c.d()) {
                es.f.a(aVar);
            }
            if (s10 == ds.c.d()) {
                return s10;
            }
            return Unit.f21786a;
        }

        @Override // k4.e
        public Object d(@NotNull Uri uri, @NotNull cs.a<? super Unit> aVar) {
            m mVar = new m(1, ds.b.c(aVar));
            mVar.t();
            this.f20590a.registerTrigger(uri, new Executor() { // from class: o.a
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    runnable.run();
                }
            }, k.a(mVar));
            Object s10 = mVar.s();
            if (s10 == ds.c.d()) {
                es.f.a(aVar);
            }
            if (s10 == ds.c.d()) {
                return s10;
            }
            return Unit.f21786a;
        }

        @Override // k4.e
        public Object e(@NotNull f fVar, @NotNull cs.a<? super Unit> aVar) {
            new m(1, ds.b.c(aVar)).t();
            throw null;
        }

        @Override // k4.e
        public Object f(@NotNull g gVar, @NotNull cs.a<? super Unit> aVar) {
            new m(1, ds.b.c(aVar)).t();
            throw null;
        }
    }

    public abstract Object a(@NotNull k4.a aVar, @NotNull cs.a<? super Unit> aVar2);

    public abstract Object b(@NotNull cs.a<? super Integer> aVar);

    public abstract Object c(@NotNull Uri uri, InputEvent inputEvent, @NotNull cs.a<? super Unit> aVar);

    public abstract Object d(@NotNull Uri uri, @NotNull cs.a<? super Unit> aVar);

    public abstract Object e(@NotNull f fVar, @NotNull cs.a<? super Unit> aVar);

    public abstract Object f(@NotNull g gVar, @NotNull cs.a<? super Unit> aVar);
}
