package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellNewOnboardingFashionTasteItemBinding.java */
/* loaded from: classes2.dex */
public abstract class f8 extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final ImageView C;

    @NonNull
    public final TextView D;
    public pl.b E;
    public String F;
    public ol.e G;

    public f8(View view, ImageView imageView, TextView textView, Object obj) {
        super(0, view, obj);
        this.C = imageView;
        this.D = textView;
    }

    public abstract void n0(String str);

    public abstract void o0(pl.b bVar);

    public abstract void p0(ol.e eVar);
}
