package fp;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.ja.catalogue.view.widget.cmsER.MediaBannerERWidget;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.at;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaBannerERWidget.kt */
/* loaded from: classes2.dex */
public final class e extends ms.j implements Function0<at> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14431a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaBannerERWidget f14432b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, MediaBannerERWidget mediaBannerERWidget) {
        super(0);
        this.f14431a = context;
        this.f14432b = mediaBannerERWidget;
    }

    @Override // kotlin.jvm.functions.Function0
    public final at invoke() {
        LayoutInflater from = LayoutInflater.from(this.f14431a);
        int i10 = at.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        at atVar = (at) v.Y(from, R.layout.plp_media_banner, this.f14432b, true, null);
        Intrinsics.checkNotNullExpressionValue(atVar, "inflate(...)");
        return atVar;
    }
}
