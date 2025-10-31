package qa;

import android.view.View;
import java.util.List;

/* compiled from: FlexContainer.java */
/* loaded from: classes.dex */
public interface a {
    void a(View view, int i10, int i11, c cVar);

    View c(int i10);

    int d(int i10, int i11, int i12);

    View e(int i10);

    int f(View view, int i10, int i11);

    int g(int i10, int i11, int i12);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<c> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    void h(View view, int i10);

    void i(c cVar);

    boolean j();

    int k(View view);

    void setFlexLines(List<c> list);
}
