package q8;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28230a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f28231b;

    public /* synthetic */ l(o oVar, int i10) {
        this.f28230a = i10;
        this.f28231b = oVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f28230a;
        o this$0 = this.f28231b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Boolean.valueOf(this$0.f28243a.m());
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Integer valueOf = Integer.valueOf(this$0.f28243a.s());
                this$0.f28245c.c(Integer.valueOf(valueOf.intValue()));
                return valueOf;
        }
    }
}
