package fp;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.ja.catalogue.view.widget.cmsER.ButtonERWidget;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.iq;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ButtonERWidget.kt */
/* loaded from: classes2.dex */
public final class b extends ms.j implements Function0<iq> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14425a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ButtonERWidget f14426b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, ButtonERWidget buttonERWidget) {
        super(0);
        this.f14425a = context;
        this.f14426b = buttonERWidget;
    }

    @Override // kotlin.jvm.functions.Function0
    public final iq invoke() {
        LayoutInflater from = LayoutInflater.from(this.f14425a);
        int i10 = iq.I;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        iq iqVar = (iq) v.Y(from, R.layout.layout_button_er_view, this.f14426b, true, null);
        Intrinsics.checkNotNullExpressionValue(iqVar, "inflate(...)");
        return iqVar;
    }
}
