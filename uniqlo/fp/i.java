package fp;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.aq;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoImageERWidget.kt */
/* loaded from: classes2.dex */
public final class i extends ms.j implements Function0<aq> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14439a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VideoImageERWidget f14440b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, VideoImageERWidget videoImageERWidget) {
        super(0);
        this.f14439a = context;
        this.f14440b = videoImageERWidget;
    }

    @Override // kotlin.jvm.functions.Function0
    public final aq invoke() {
        LayoutInflater from = LayoutInflater.from(this.f14439a);
        int i10 = aq.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        aq aqVar = (aq) v.Y(from, R.layout.image_video_er_widget, this.f14440b, true, null);
        Intrinsics.checkNotNullExpressionValue(aqVar, "inflate(...)");
        return aqVar;
    }
}
