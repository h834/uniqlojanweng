package q8;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28210a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f28211b;

    public /* synthetic */ h(o oVar, int i10) {
        this.f28210a = i10;
        this.f28211b = oVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f28210a;
        o this$0 = this.f28211b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.f28243a.e();
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Boolean.valueOf(this$0.f28243a.k());
        }
    }
}
