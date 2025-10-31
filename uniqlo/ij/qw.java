package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.QuantityView;

/* compiled from: ViewQuantityBinding.java */
/* loaded from: classes2.dex */
public abstract class qw extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final ImageView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final ImageView E;
    public QuantityView F;

    public qw(View view, ImageView imageView, ImageView imageView2, TextView textView, Object obj) {
        super(3, view, obj);
        this.C = imageView;
        this.D = textView;
        this.E = imageView2;
    }

    public abstract void n0(QuantityView quantityView);
}
