package q8;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class x implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28274a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28275b;

    public /* synthetic */ x(t0 t0Var, int i10) {
        this.f28274a = i10;
        this.f28275b = t0Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f28274a;
        t0 this$0 = this.f28275b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Long.valueOf(this$0.f28267a.K());
            case 1:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Long.valueOf(this$0.f28267a.p0());
            case 2:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Boolean.valueOf(this$0.f28267a.n());
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Long.valueOf(this$0.f28267a.e0());
        }
    }
}
