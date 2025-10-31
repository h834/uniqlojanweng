package com.uniqlo.ja.catalogue.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;

/* compiled from: RatingView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RatingView extends LinearLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.view_rating_stars, (ViewGroup) this, true);
    }

    public static final void a(@NotNull RatingView view, float f10) {
        boolean z10;
        String valueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        View findViewById = view.findViewById(R.id.singleStarReview);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        TextView textView = (TextView) findViewById;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (f10 == 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueOf = "0";
        } else {
            valueOf = String.valueOf(f10);
        }
        textView.setText(valueOf);
        ((RatingBar) view.findViewById(R.id.ratingBar)).setVisibility(8);
    }

    public static final void b(@NotNull RatingView view, float f10) {
        Intrinsics.checkNotNullParameter(view, "view");
        View findViewById = view.findViewById(R.id.ratingBar);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        RatingBar ratingBar = (RatingBar) findViewById;
        Intrinsics.checkNotNullParameter(ratingBar, "<this>");
        if (f10 % 1 >= 0.5f) {
            ratingBar.setRating(((int) f10) + 0.5f);
        } else {
            ratingBar.setRating((int) f10);
        }
    }

    public static final void c(@NotNull RatingView view, @NotNull String ratingsCount) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(ratingsCount, "ratingsCount");
        if (r.q(ratingsCount, "+", false)) {
            ((TextView) view.findViewById(R.id.ratingsCountText)).setText("(999+)");
            return;
        }
        Integer f10 = m.f(ratingsCount);
        if (f10 != null) {
            if (f10.intValue() > 999) {
                ((TextView) view.findViewById(R.id.ratingsCountText)).setText("(999+)");
                return;
            }
            ((TextView) view.findViewById(R.id.ratingsCountText)).setText("(" + ratingsCount + ")");
        }
    }
}
