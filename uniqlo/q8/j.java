package q8;

import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28220a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f28221b;

    public /* synthetic */ j(o oVar, int i10) {
        this.f28220a = i10;
        this.f28221b = oVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f28220a;
        o this$0 = this.f28221b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28243a.n();
                this$0.f28243a.y(false);
                return Unit.f21786a;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28243a.x();
                return Unit.f21786a;
        }
    }
}
