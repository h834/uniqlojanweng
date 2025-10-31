package jd;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.m0;

/* compiled from: MaterialAutoCompleteTextView.java */
/* loaded from: classes2.dex */
public final class p implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f17972a;

    public p(q qVar) {
        this.f17972a = qVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        Object item;
        int selectedItemPosition;
        View view2 = null;
        q qVar = this.f17972a;
        if (i10 < 0) {
            m0 m0Var = qVar.f17973e;
            if (!m0Var.a()) {
                item = null;
            } else {
                item = m0Var.f2637c.getSelectedItem();
            }
        } else {
            item = qVar.getAdapter().getItem(i10);
        }
        q.a(qVar, item);
        AdapterView.OnItemClickListener onItemClickListener = qVar.getOnItemClickListener();
        m0 m0Var2 = qVar.f17973e;
        if (onItemClickListener != null) {
            if (view == null || i10 < 0) {
                if (m0Var2.a()) {
                    view2 = m0Var2.f2637c.getSelectedView();
                }
                view = view2;
                if (!m0Var2.a()) {
                    selectedItemPosition = -1;
                } else {
                    selectedItemPosition = m0Var2.f2637c.getSelectedItemPosition();
                }
                i10 = selectedItemPosition;
                if (!m0Var2.a()) {
                    j10 = Long.MIN_VALUE;
                } else {
                    j10 = m0Var2.f2637c.getSelectedItemId();
                }
            }
            onItemClickListener.onItemClick(m0Var2.f2637c, view, i10, j10);
        }
        m0Var2.dismiss();
    }
}
