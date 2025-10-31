package zf;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: BackButtonHandler.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f38367a;

    /* renamed from: b, reason: collision with root package name */
    public final View.OnClickListener f38368b;

    public a(ViewGroup viewGroup, View.OnClickListener onClickListener) {
        this.f38367a = viewGroup;
        this.f38368b = onClickListener;
    }

    public final Boolean a(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            View.OnClickListener onClickListener = this.f38368b;
            if (onClickListener != null) {
                onClickListener.onClick(this.f38367a);
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        return null;
    }
}
