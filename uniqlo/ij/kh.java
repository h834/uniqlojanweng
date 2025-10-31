package ij;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellStoreSelectionSelectedStoreBinding.java */
/* loaded from: classes2.dex */
public abstract class kh extends h1.v {

    @NonNull
    public final Button C;

    @NonNull
    public final TextView D;
    public um.z E;
    public qm.g F;

    public kh(View view, Button button, TextView textView, Object obj) {
        super(0, view, obj);
        this.C = button;
        this.D = textView;
    }

    public abstract void n0(qm.g gVar);

    public abstract void o0(um.z zVar);
}
