package fp;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.ja.catalogue.view.widget.cmsER.LinkERWidget;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.qs;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LinkERWidget.kt */
/* loaded from: classes2.dex */
public final class d extends ms.j implements Function0<qs> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14429a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkERWidget f14430b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, LinkERWidget linkERWidget) {
        super(0);
        this.f14429a = context;
        this.f14430b = linkERWidget;
    }

    @Override // kotlin.jvm.functions.Function0
    public final qs invoke() {
        LayoutInflater from = LayoutInflater.from(this.f14429a);
        int i10 = qs.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        qs qsVar = (qs) v.Y(from, R.layout.link_layout_widget, this.f14430b, true, null);
        Intrinsics.checkNotNullExpressionValue(qsVar, "inflate(...)");
        return qsVar;
    }
}
