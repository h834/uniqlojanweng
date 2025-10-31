package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class MaterialCalendarGridView extends GridView {

    /* renamed from: a, reason: collision with root package name */
    public final Calendar f9199a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9200b;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f9199a = e0.e(null);
        if (r.C0(getContext())) {
            setNextFocusLeftId(R.id.cancel_button);
            setNextFocusRightId(R.id.confirm_button);
        }
        this.f9200b = r.D0(getContext(), R.attr.nestedScrollable);
        v0.e0.m(this, new q());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final w getAdapter2() {
        return (w) super.getAdapter();
    }

    public final View b(int i10) {
        return getChildAt(i10 - getFirstVisiblePosition());
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        w wVar;
        Iterator<u0.c<Long, Long>> it;
        int i10;
        int i11;
        boolean z10;
        int b9;
        int width;
        int b10;
        int width2;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z11;
        boolean z12;
        int left;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        w adapter = getAdapter();
        d<?> dVar = adapter.f9292b;
        c cVar = adapter.f9294d;
        int max = Math.max(adapter.b(), getFirstVisiblePosition());
        int b11 = adapter.b();
        v vVar = adapter.f9291a;
        int min = Math.min((b11 + vVar.f9286e) - 1, getLastVisiblePosition());
        Long item = adapter.getItem(max);
        Long item2 = adapter.getItem(min);
        Iterator<u0.c<Long, Long>> it2 = dVar.m().iterator();
        while (it2.hasNext()) {
            u0.c<Long, Long> next = it2.next();
            Long l10 = next.f31955a;
            if (l10 != null) {
                Long l11 = next.f31956b;
                if (l11 != null) {
                    long longValue = l10.longValue();
                    long longValue2 = l11.longValue();
                    Long valueOf = Long.valueOf(longValue);
                    Long valueOf2 = Long.valueOf(longValue2);
                    if (item != null && item2 != null && valueOf != null && valueOf2 != null && valueOf.longValue() <= item2.longValue() && valueOf2.longValue() >= item.longValue()) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (!z10) {
                        boolean b12 = xc.p.b(this);
                        long longValue3 = item.longValue();
                        Calendar calendar = materialCalendarGridView.f9199a;
                        if (longValue < longValue3) {
                            if (max % vVar.f9285d == 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                left = 0;
                            } else if (!b12) {
                                left = materialCalendarGridView.b(max - 1).getRight();
                            } else {
                                left = materialCalendarGridView.b(max - 1).getLeft();
                            }
                            width = left;
                            b9 = max;
                        } else {
                            calendar.setTimeInMillis(longValue);
                            b9 = adapter.b() + (calendar.get(5) - 1);
                            View b13 = materialCalendarGridView.b(b9);
                            width = (b13.getWidth() / 2) + b13.getLeft();
                        }
                        if (longValue2 > item2.longValue()) {
                            if ((min + 1) % vVar.f9285d == 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                width2 = getWidth();
                            } else if (!b12) {
                                width2 = materialCalendarGridView.b(min).getRight();
                            } else {
                                width2 = materialCalendarGridView.b(min).getLeft();
                            }
                            b10 = min;
                        } else {
                            calendar.setTimeInMillis(longValue2);
                            b10 = adapter.b() + (calendar.get(5) - 1);
                            View b14 = materialCalendarGridView.b(b10);
                            width2 = (b14.getWidth() / 2) + b14.getLeft();
                        }
                        int itemId = (int) adapter.getItemId(b9);
                        i10 = max;
                        i11 = min;
                        int itemId2 = (int) adapter.getItemId(b10);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            w wVar2 = adapter;
                            int numColumns2 = (getNumColumns() + numColumns) - 1;
                            View b15 = materialCalendarGridView.b(numColumns);
                            int top = b15.getTop() + cVar.f9222a.f9216a.top;
                            Iterator<u0.c<Long, Long>> it3 = it2;
                            int bottom = b15.getBottom() - cVar.f9222a.f9216a.bottom;
                            if (!b12) {
                                if (numColumns > b9) {
                                    i14 = 0;
                                } else {
                                    i14 = width;
                                }
                                if (b10 > numColumns2) {
                                    i15 = getWidth();
                                } else {
                                    i15 = width2;
                                }
                            } else {
                                if (b10 > numColumns2) {
                                    i12 = 0;
                                } else {
                                    i12 = width2;
                                }
                                if (numColumns > b9) {
                                    i13 = getWidth();
                                } else {
                                    i13 = width;
                                }
                                int i16 = i13;
                                i14 = i12;
                                i15 = i16;
                            }
                            canvas.drawRect(i14, top, i15, bottom, cVar.h);
                            itemId++;
                            materialCalendarGridView = this;
                            itemId2 = itemId2;
                            adapter = wVar2;
                            it2 = it3;
                        }
                        wVar = adapter;
                        it = it2;
                    }
                }
            } else {
                wVar = adapter;
                it = it2;
                i10 = max;
                i11 = min;
            }
            materialCalendarGridView = this;
            max = i10;
            min = i11;
            adapter = wVar;
            it2 = it;
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (z10) {
            if (i10 == 33) {
                w adapter = getAdapter();
                setSelection((adapter.b() + adapter.f9291a.f9286e) - 1);
                return;
            } else if (i10 == 130) {
                setSelection(getAdapter().b());
                return;
            } else {
                super.onFocusChanged(true, i10, rect);
                return;
            }
        }
        super.onFocusChanged(false, i10, rect);
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!super.onKeyDown(i10, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().b()) {
            return true;
        }
        if (19 != i10) {
            return false;
        }
        setSelection(getAdapter().b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.f9200b) {
            super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
            getLayoutParams().height = getMeasuredHeight();
            return;
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i10) {
        if (i10 < getAdapter().b()) {
            super.setSelection(getAdapter().b());
        } else {
            super.setSelection(i10);
        }
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof w) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), w.class.getCanonicalName()));
    }
}
