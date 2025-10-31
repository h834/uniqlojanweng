package q8;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28236a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28237b;

    public /* synthetic */ m0(t0 t0Var, int i10) {
        this.f28236a = i10;
        this.f28237b = t0Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f28236a;
        t0 this$0 = this.f28237b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.f28267a.l0();
            case 1:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Boolean.valueOf(this$0.f28267a.B0());
            case 2:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Boolean.valueOf(this$0.f28267a.M());
            case 3:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Boolean.valueOf(this$0.f28267a.H());
            case 4:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.f28267a.q();
            case 5:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Boolean.valueOf(this$0.f28267a.A());
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.f28267a.C();
        }
    }
}
