package wj;

import com.fastretailing.data.preferences.entity.StoreMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BarcodeReaderViewModel.kt */
/* loaded from: classes2.dex */
public final class n extends ms.j implements Function1<StoreMode, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f34340a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(y yVar) {
        super(1);
        this.f34340a = yVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(StoreMode storeMode) {
        StoreMode it = storeMode;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getStartTime() > 0) {
            this.f34340a.H.c(new Pair<>(it.getStoreId(), it.getStoreName()));
        }
        return Unit.f21786a;
    }
}
