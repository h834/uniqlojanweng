package fp;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.ja.catalogue.view.widget.cmsER.ImagePlusTextERWidget;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.yp;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImagePlusTextERWidget.kt */
/* loaded from: classes2.dex */
public final class c extends ms.j implements Function0<yp> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14427a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImagePlusTextERWidget f14428b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, ImagePlusTextERWidget imagePlusTextERWidget) {
        super(0);
        this.f14427a = context;
        this.f14428b = imagePlusTextERWidget;
    }

    @Override // kotlin.jvm.functions.Function0
    public final yp invoke() {
        LayoutInflater from = LayoutInflater.from(this.f14427a);
        int i10 = yp.O;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        yp ypVar = (yp) v.Y(from, R.layout.image_plus_text_er_widget, this.f14428b, true, null);
        Intrinsics.checkNotNullExpressionValue(ypVar, "inflate(...)");
        return ypVar;
    }
}
