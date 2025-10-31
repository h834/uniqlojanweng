package pm;

import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27603a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StoreListUseCaseImpl f27604b;

    public /* synthetic */ c0(StoreListUseCaseImpl storeListUseCaseImpl, int i10) {
        this.f27603a = i10;
        this.f27604b = storeListUseCaseImpl;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f27603a;
        StoreListUseCaseImpl this$0 = this.f27604b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f10678r.c(Boolean.FALSE);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Pair<Double, Double> pair = StoreListUseCaseImpl.f10666y;
                this$0.E5();
                return;
        }
    }
}
