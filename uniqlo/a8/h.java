package a8;

import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f404a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f405b;

    public /* synthetic */ h(i iVar, int i10) {
        this.f404a = i10;
        this.f405b = iVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f404a;
        i this$0 = this.f405b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String b9 = this$0.f408c.b();
                Intrinsics.c(b9);
                return b9;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String a10 = this$0.f409d.a();
                return new Pair(a10, this$0.e(a10));
        }
    }
}
