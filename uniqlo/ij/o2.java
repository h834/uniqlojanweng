package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.FavoriteButton;

/* compiled from: CellFavoriteSizeSelectionBinding.java */
/* loaded from: classes2.dex */
public abstract class o2 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final FavoriteButton E;
    public pk.p F;
    public pk.a G;
    public pk.k H;

    public o2(Object obj, View view, TextView textView, ConstraintLayout constraintLayout, FavoriteButton favoriteButton) {
        super(0, view, obj);
        this.C = textView;
        this.D = constraintLayout;
        this.E = favoriteButton;
    }

    public abstract void n0(pk.a aVar);

    public abstract void o0(pk.p pVar);

    public abstract void p0(pk.k kVar);
}
