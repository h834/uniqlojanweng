package fp;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.ja.catalogue.view.widget.cmsER.AnnotationERWidget;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnnotationERWidget.kt */
/* loaded from: classes2.dex */
public final class a extends ms.j implements Function0<y> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14423a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AnnotationERWidget f14424b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, AnnotationERWidget annotationERWidget) {
        super(0);
        this.f14423a = context;
        this.f14424b = annotationERWidget;
    }

    @Override // kotlin.jvm.functions.Function0
    public final y invoke() {
        LayoutInflater from = LayoutInflater.from(this.f14423a);
        int i10 = y.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        y yVar = (y) v.Y(from, R.layout.annotation_er, this.f14424b, true, null);
        Intrinsics.checkNotNullExpressionValue(yVar, "inflate(...)");
        return yVar;
    }
}
