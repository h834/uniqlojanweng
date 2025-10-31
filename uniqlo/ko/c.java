package ko;

import android.widget.ImageView;
import ij.ku;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: ProductListBannerAdapter.kt */
/* loaded from: classes2.dex */
public final class c extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ku f21509a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ku kuVar) {
        super(1);
        this.f21509a = kuVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        boolean booleanValue = bool.booleanValue();
        ku kuVar = this.f21509a;
        if (booleanValue) {
            kuVar.C.setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            kuVar.C.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        return Unit.f21786a;
    }
}
