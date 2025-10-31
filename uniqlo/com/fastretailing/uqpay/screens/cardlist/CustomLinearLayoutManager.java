package com.fastretailing.uqpay.screens.cardlist;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;

/* compiled from: CardListHelper.kt */
@Metadata
/* loaded from: classes.dex */
public final class CustomLinearLayoutManager extends LinearLayoutManager {
    public boolean M;

    public CustomLinearLayoutManager() {
        super(1);
        this.M = true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final boolean p() {
        if (this.M && super.p()) {
            return true;
        }
        return false;
    }
}
