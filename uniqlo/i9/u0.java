package i9;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: LibPaymentDialogCardMenuBinding.java */
/* loaded from: classes.dex */
public abstract class u0 extends h1.v {
    public static final /* synthetic */ int F = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final RecyclerView D;
    public String E;

    public u0(View view, TextView textView, RecyclerView recyclerView, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = recyclerView;
    }

    public abstract void n0(String str);
}
