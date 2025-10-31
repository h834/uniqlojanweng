package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FragmentIqChatSettingBinding.java */
/* loaded from: classes2.dex */
public abstract class gm extends h1.v {
    public static final /* synthetic */ int E = 0;

    @NonNull
    public final RecyclerView C;

    @NonNull
    public final Toolbar D;

    public gm(Object obj, View view, RecyclerView recyclerView, Toolbar toolbar) {
        super(0, view, obj);
        this.C = recyclerView;
        this.D = toolbar;
    }
}
