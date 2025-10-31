package ij;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellStoreEmptyBinding.java */
/* loaded from: classes2.dex */
public abstract class fg extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final LinearLayout D;

    public fg(View view, LinearLayout linearLayout, TextView textView, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = linearLayout;
    }
}
