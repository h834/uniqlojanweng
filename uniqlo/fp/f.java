package fp;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.ja.catalogue.view.widget.cmsER.MediaEnhancementCornerContent;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.us;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaEnhancementCornerWidget.kt */
/* loaded from: classes2.dex */
public final class f extends ms.j implements Function0<us> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14433a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEnhancementCornerContent f14434b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, MediaEnhancementCornerContent mediaEnhancementCornerContent) {
        super(0);
        this.f14433a = context;
        this.f14434b = mediaEnhancementCornerContent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final us invoke() {
        LayoutInflater from = LayoutInflater.from(this.f14433a);
        int i10 = us.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        us usVar = (us) v.Y(from, R.layout.plp_er_media_enhancement_corner_content, this.f14434b, true, null);
        Intrinsics.checkNotNullExpressionValue(usVar, "inflate(...)");
        return usVar;
    }
}
