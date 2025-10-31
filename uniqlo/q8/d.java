package q8;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28188a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f28189b;

    public /* synthetic */ d(o oVar, int i10) {
        this.f28188a = i10;
        this.f28189b = oVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f28188a;
        o this$0 = this.f28189b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String f10 = this$0.f28243a.f();
                if (f10 == null) {
                    return "";
                }
                return f10;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Boolean.valueOf(this$0.f28243a.j());
        }
    }
}
