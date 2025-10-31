package ij;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;

/* compiled from: ViewStoreListFilterSearchBinding.java */
/* loaded from: classes2.dex */
public abstract class ky extends h1.v {

    @NonNull
    public final EditText C;

    @NonNull
    public final LinearLayout D;
    public pm.s E;

    public ky(Object obj, View view, EditText editText, LinearLayout linearLayout) {
        super(3, view, obj);
        this.C = editText;
        this.D = linearLayout;
    }

    public abstract void n0(pm.s sVar);
}
