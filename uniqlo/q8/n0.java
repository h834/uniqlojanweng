package q8;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class n0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28241a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28242b;

    public /* synthetic */ n0(t0 t0Var, int i10) {
        this.f28241a = i10;
        this.f28242b = t0Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f28241a;
        t0 this$0 = this.f28242b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.f28267a.i();
            case 1:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Boolean.valueOf(this$0.f28267a.C0());
            case 2:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Long.valueOf(this$0.f28267a.z());
            case 3:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.f28267a.w0();
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.f28267a.y();
        }
    }
}
