package q8;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28228a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28229b;

    public /* synthetic */ k0(t0 t0Var, int i10) {
        this.f28228a = i10;
        this.f28229b = t0Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f28228a;
        t0 this$0 = this.f28229b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Long.valueOf(this$0.f28267a.q0());
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.f28267a.U();
        }
    }
}
