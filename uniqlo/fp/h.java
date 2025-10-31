package fp;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.ja.catalogue.view.widget.cmsER.TextERWidget;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.yt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextERWidget.kt */
/* loaded from: classes2.dex */
public final class h extends ms.j implements Function0<yt> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14437a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextERWidget f14438b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, TextERWidget textERWidget) {
        super(0);
        this.f14437a = context;
        this.f14438b = textERWidget;
    }

    @Override // kotlin.jvm.functions.Function0
    public final yt invoke() {
        LayoutInflater from = LayoutInflater.from(this.f14437a);
        int i10 = yt.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        yt ytVar = (yt) v.Y(from, R.layout.text_er, this.f14438b, true, null);
        Intrinsics.checkNotNullExpressionValue(ytVar, "inflate(...)");
        return ytVar;
    }
}
