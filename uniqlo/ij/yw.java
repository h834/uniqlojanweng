package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.RatingView;

/* compiled from: ViewReviewRatingBinding.java */
/* loaded from: classes2.dex */
public abstract class yw extends h1.v {

    @NonNull
    public final RatingView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;
    public gm.l F;

    public yw(Object obj, View view, RatingView ratingView, TextView textView, TextView textView2) {
        super(1, view, obj);
        this.C = ratingView;
        this.D = textView;
        this.E = textView2;
    }

    public abstract void n0(gm.l lVar);
}
