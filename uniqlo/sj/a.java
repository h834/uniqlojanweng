package sj;

import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.p;
import zr.z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AccountMenu.kt */
/* loaded from: classes2.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a ADDRESS_BOOK;
    public static final a CONFIRM_MYSIZE;
    public static final a CREDIT_CARD;

    @NotNull
    public static final C0432a Companion;
    public static final a EDIT_ACCOUNT;
    public static final a EDIT_EMAIL;
    public static final a EDIT_PASSWORD;
    public static final a GIFT_CARD;
    public static final a LOGOUT;
    public static final a ORDER_SETTING;
    public static final a SUBMITTED_REVIEW;
    public static final a WITHDRAW;

    @NotNull
    private static final List<a> setting;
    private final int label;

    /* compiled from: AccountMenu.kt */
    /* renamed from: sj.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0432a {
    }

    private static final /* synthetic */ a[] $values() {
        return new a[]{EDIT_ACCOUNT, EDIT_EMAIL, EDIT_PASSWORD, ORDER_SETTING, CREDIT_CARD, GIFT_CARD, ADDRESS_BOOK, CONFIRM_MYSIZE, SUBMITTED_REVIEW, LOGOUT, WITHDRAW};
    }

    static {
        a aVar = new a("EDIT_ACCOUNT", 0, R.string.text_memberinfo_edit);
        EDIT_ACCOUNT = aVar;
        a aVar2 = new a("EDIT_EMAIL", 1, R.string.text_change_email_title);
        EDIT_EMAIL = aVar2;
        a aVar3 = new a("EDIT_PASSWORD", 2, R.string.text_edit_pw_title);
        EDIT_PASSWORD = aVar3;
        a aVar4 = new a("ORDER_SETTING", 3, R.string.text_express_order_setting_title);
        ORDER_SETTING = aVar4;
        a aVar5 = new a("CREDIT_CARD", 4, R.string.text_creditcard_list);
        CREDIT_CARD = aVar5;
        a aVar6 = new a("GIFT_CARD", 5, R.string.text_uq_gift_card_balance_expire_date_check);
        GIFT_CARD = aVar6;
        a aVar7 = new a("ADDRESS_BOOK", 6, R.string.text_addressbook_edit);
        ADDRESS_BOOK = aVar7;
        a aVar8 = new a("CONFIRM_MYSIZE", 7, R.string.text_mysize_confirm_edit);
        CONFIRM_MYSIZE = aVar8;
        a aVar9 = new a("SUBMITTED_REVIEW", 8, R.string.text_see_all_submited_review);
        SUBMITTED_REVIEW = aVar9;
        LOGOUT = new a("LOGOUT", 9, R.string.text_logout);
        WITHDRAW = new a("WITHDRAW", 10, R.string.text_withdraw_from_app_membership);
        a[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new C0432a();
        setting = p.e(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9);
    }

    private a(String str, int i10, int i11) {
        this.label = i11;
    }

    @NotNull
    public static fs.a<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final int getLabel() {
        return this.label;
    }

    public final boolean isLast(@NotNull b group) {
        Intrinsics.checkNotNullParameter(group, "group");
        if (this == z.A(group.f30843a) || this == z.A(group.f30844b)) {
            return true;
        }
        return false;
    }
}
