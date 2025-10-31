package fp;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.ja.catalogue.view.widget.cmsER.MediaEnhancementERWidget;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.et;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaEnhancementERWidget.kt */
/* loaded from: classes2.dex */
public final class g extends ms.j implements Function0<et> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14435a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEnhancementERWidget f14436b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, MediaEnhancementERWidget mediaEnhancementERWidget) {
        super(0);
        this.f14435a = context;
        this.f14436b = mediaEnhancementERWidget;
    }

    @Override // kotlin.jvm.functions.Function0
    public final et invoke() {
        LayoutInflater from = LayoutInflater.from(this.f14435a);
        int i10 = et.J;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        et etVar = (et) v.Y(from, R.layout.plp_media_enhancement_er, this.f14436b, true, null);
        Intrinsics.checkNotNullExpressionValue(etVar, "inflate(...)");
        return etVar;
    }
}
