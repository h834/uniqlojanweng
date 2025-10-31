package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;

/* compiled from: FragmentBarcodereaderBinding.java */
/* loaded from: classes2.dex */
public abstract class kl extends h1.v {
    public static final /* synthetic */ int K = 0;

    @NonNull
    public final Toolbar C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final DecoratedBarcodeView E;

    @NonNull
    public final ImageView F;

    @NonNull
    public final ow G;

    @NonNull
    public final ImageView H;

    @NonNull
    public final TextView I;
    public wj.y J;

    public kl(Object obj, View view, Toolbar toolbar, RecyclerView recyclerView, DecoratedBarcodeView decoratedBarcodeView, ImageView imageView, ow owVar, ImageView imageView2, TextView textView) {
        super(3, view, obj);
        this.C = toolbar;
        this.D = recyclerView;
        this.E = decoratedBarcodeView;
        this.F = imageView;
        this.G = owVar;
        this.H = imageView2;
        this.I = textView;
    }

    public abstract void n0(wj.y yVar);
}
