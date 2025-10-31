package gl;

import an.s1;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lj.l0;
import org.jetbrains.annotations.NotNull;
import q8.a1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MemberMenu.kt */
/* loaded from: classes2.dex */
public final class c {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c APP_SETTING;
    public static final c APP_SETTING_PLST;
    public static final c BANNER;
    public static final c CONTACT;
    public static final c COUPON;

    @NotNull
    public static final a Companion;
    public static final c FAQ;
    public static final c FUN_CONTENTS;
    public static final c HOW_TO_USE;
    public static final c INFORMATION_SETTING;
    public static final c IQ_CHAT;
    public static final c IQ_CHAT_CONTACT;
    public static final c OPINION_REQUEST;
    public static final c ORDER_HISTORY;
    public static final c ORDER_HISTORY_PLST;
    public static final c OSS_LICENSES;
    public static final c PAYMENT = new c("PAYMENT", 0, R.string.member_payment, null, null, null, 8, null);
    public static final c PERSONALIZED_STORE_BANNER;

    @NotNull
    private static final List<c> PLSTIconList;

    @NotNull
    private static final List<c> PLSTMenuList;
    public static final c PRIVACY_POLICY;
    public static final c PRIVACY_SETTINGS;
    public static final c PURCHASE_HISTORY;
    public static final c QUESTIONNAIRE;
    public static final c QUESTIONNAIRE_PLST;
    public static final c SHOPPING_GUIDE;
    public static final c SPECIFIED_COMMERCIAL_TRANSACTION;
    public static final c STORE_LOCATOR;
    public static final c TERMS_AND_CONDITIONS;
    public static final c TICKER;

    @NotNull
    private static final List<c> UQIconList;
    public static final c UQ_WALLET_SETTING;
    public static final c VERSION;
    private final Integer icon;
    private final Integer iconExtra;
    private final String titleArg;
    private final int titleRes;

    /* compiled from: MemberMenu.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ c[] $values() {
        return new c[]{PAYMENT, COUPON, STORE_LOCATOR, FUN_CONTENTS, QUESTIONNAIRE, QUESTIONNAIRE_PLST, IQ_CHAT_CONTACT, PURCHASE_HISTORY, ORDER_HISTORY, ORDER_HISTORY_PLST, INFORMATION_SETTING, UQ_WALLET_SETTING, APP_SETTING, APP_SETTING_PLST, CONTACT, HOW_TO_USE, SHOPPING_GUIDE, FAQ, OPINION_REQUEST, TERMS_AND_CONDITIONS, PRIVACY_POLICY, SPECIFIED_COMMERCIAL_TRANSACTION, VERSION, PRIVACY_SETTINGS, OSS_LICENSES, TICKER, PERSONALIZED_STORE_BANNER, BANNER, IQ_CHAT};
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x031d, code lost:
    
        if (lj.l0.a(r0) == an.s1.US) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    static {
        c cVar = new c("COUPON", 1, R.string.text_app_coupon_menu, null, Integer.valueOf(R.drawable.icn_coupon), Integer.valueOf(R.drawable.icn_coupon_new));
        COUPON = cVar;
        STORE_LOCATOR = new c("STORE_LOCATOR", 2, R.string.text_storesearch, null, null, null);
        FUN_CONTENTS = new c("FUN_CONTENTS", 3, R.string.text_fun_contents, 0 == true ? 1 : 0, Integer.valueOf(R.drawable.icn_pleasure), 0 == true ? 1 : 0, 8, null);
        c cVar2 = new c("QUESTIONNAIRE", 4, R.string.text_store_srvice_questionaire, null, Integer.valueOf(R.drawable.icn_form), null, 8, null);
        QUESTIONNAIRE = cVar2;
        c cVar3 = new c("QUESTIONNAIRE_PLST", 5, R.string.text_store_srvice_questionaire, null, Integer.valueOf(R.drawable.ic_form), null, 8, null);
        QUESTIONNAIRE_PLST = cVar3;
        Integer num = null;
        IQ_CHAT_CONTACT = new c("IQ_CHAT_CONTACT", 6, R.string.text_iq_chat_inquiry_app, null, Integer.valueOf(R.drawable.iqchat_black_icon), num, 8, null);
        Integer num2 = null;
        c cVar4 = new c("PURCHASE_HISTORY", 7, R.string.text_purchase_history, 0 == true ? 1 : 0, Integer.valueOf(R.drawable.ic_common_purchasehistory), 0 == true ? 1 : 0, 8, null);
        PURCHASE_HISTORY = cVar4;
        c cVar5 = new c("ORDER_HISTORY", 8, R.string.text_orderhistory_title, null, Integer.valueOf(R.drawable.ic_common_orderhistory), null, 8, null);
        ORDER_HISTORY = cVar5;
        c cVar6 = new c("ORDER_HISTORY_PLST", 9, R.string.text_orderhistory_title, null, Integer.valueOf(R.drawable.ic_box), null, 8, null);
        ORDER_HISTORY_PLST = cVar6;
        Integer num3 = null;
        int i10 = 8;
        DefaultConstructorMarker defaultConstructorMarker = null;
        c cVar7 = new c("INFORMATION_SETTING", 10, R.string.text_app_memberinfo_profilesettings, 0 == true ? 1 : 0, Integer.valueOf(R.drawable.ic_common_profile), num3, i10, defaultConstructorMarker);
        INFORMATION_SETTING = cVar7;
        UQ_WALLET_SETTING = new c("UQ_WALLET_SETTING", 11, R.string.member_uq_wallet_setting, null, Integer.valueOf(R.drawable.icn_wallet), null, 8, null);
        c cVar8 = new c("APP_SETTING", 12, R.string.text_app_setting, 0 == true ? 1 : 0, Integer.valueOf(R.drawable.icn_settings), num3, i10, defaultConstructorMarker);
        APP_SETTING = cVar8;
        Integer num4 = null;
        int i11 = 8;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        c cVar9 = new c("APP_SETTING_PLST", 13, R.string.text_app_setting, null, Integer.valueOf(R.drawable.ic_settings), num4, i11, defaultConstructorMarker2);
        APP_SETTING_PLST = cVar9;
        CONTACT = new c("CONTACT", 14, R.string.member_contact, 0 == true ? 1 : 0, Integer.valueOf(R.drawable.icn_call), num3, i10, defaultConstructorMarker);
        c cVar10 = new c("HOW_TO_USE", 15, R.string.text_uqapp_instruction, 0 == true ? 1 : 0, null, num4, i11, defaultConstructorMarker2);
        HOW_TO_USE = cVar10;
        SHOPPING_GUIDE = new c("SHOPPING_GUIDE", 16, R.string.text_shopping_guide, null, null, null, 8, null);
        c cVar11 = new c("FAQ", 17, R.string.text_faq, null, null, null, 8, 0 == true ? 1 : 0);
        FAQ = cVar11;
        OPINION_REQUEST = new c("OPINION_REQUEST", 18, R.string.text_opinions, null, null, null, 8, 0 == true ? 1 : 0);
        c cVar12 = new c("TERMS_AND_CONDITIONS", 19, R.string.text_termsofuse, null, num, null, 8, null);
        TERMS_AND_CONDITIONS = cVar12;
        c cVar13 = new c("PRIVACY_POLICY", 20, R.string.text_privacy_policy, null, null, 0 == true ? 1 : 0, 8, 0 == true ? 1 : 0);
        PRIVACY_POLICY = cVar13;
        Integer num5 = null;
        int i12 = 8;
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        c cVar14 = new c("SPECIFIED_COMMERCIAL_TRANSACTION", 21, R.string.text_displayed_based_on_act_of_specified_commecial_transaction, 0 == true ? 1 : 0, num2, num5, i12, defaultConstructorMarker3);
        SPECIFIED_COMMERCIAL_TRANSACTION = cVar14;
        VERSION = new c("VERSION", 22, R.string.text_version, "7.25.700", null, 0 == true ? 1 : 0, 8, null);
        Integer num6 = null;
        int i13 = 8;
        DefaultConstructorMarker defaultConstructorMarker4 = null;
        PRIVACY_SETTINGS = new c("PRIVACY_SETTINGS", 23, R.string.text_privacy_settings, 0 == true ? 1 : 0, Integer.valueOf(R.drawable.ic_privacy), num6, i13, defaultConstructorMarker4);
        OSS_LICENSES = new c("OSS_LICENSES", 24, R.string.text_app_oss_licenses, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 8, null);
        TICKER = new c("TICKER", 25, 0, 0 == true ? 1 : 0, null, num6, i13, defaultConstructorMarker4);
        PERSONALIZED_STORE_BANNER = new c("PERSONALIZED_STORE_BANNER", 26, 0, 0 == true ? 1 : 0, num2, num5, i12, defaultConstructorMarker3);
        BANNER = new c("BANNER", 27, 0, 0 == true ? 1 : 0, null, null, 8, null);
        c cVar15 = new c("IQ_CHAT", 28, R.string.text_iq_chat_inquiry_app, null, Integer.valueOf(R.drawable.ic_common_iqchat), null, 8, 0 == true ? 1 : 0);
        IQ_CHAT = cVar15;
        c[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
        PLSTIconList = zr.p.e(cVar7, cVar6, cVar4, cVar, cVar3, cVar9);
        c[] cVarArr = new c[6];
        cVarArr[0] = cVar7;
        cVarArr[1] = cVar5;
        cVarArr[2] = cVar4;
        cVarArr[3] = cVar;
        a1 a1Var = ac.g.f451b;
        if (a1Var != null) {
            if (l0.a(a1Var) != s1.JP) {
                a1 a1Var2 = ac.g.f451b;
                if (a1Var2 == null) {
                    Intrinsics.k("regionPreferences");
                    throw null;
                }
            }
            cVar2 = cVar15;
            cVarArr[4] = cVar2;
            cVarArr[5] = cVar8;
            UQIconList = zr.p.e(cVarArr);
            PLSTMenuList = zr.p.e(cVar10, cVar11, cVar12, cVar13, cVar14);
            return;
        }
        Intrinsics.k("regionPreferences");
        throw null;
    }

    private c(String str, int i10, int i11, String str2, Integer num, Integer num2) {
        this.titleRes = i11;
        this.titleArg = str2;
        this.icon = num;
        this.iconExtra = num2;
    }

    @NotNull
    public static fs.a<c> getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final Integer getIcon() {
        return this.icon;
    }

    public final Integer getIconExtra() {
        return this.iconExtra;
    }

    public final String getTitleArg() {
        return this.titleArg;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    public /* synthetic */ c(String str, int i10, int i11, String str2, Integer num, Integer num2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, i11, (i12 & 2) != 0 ? null : str2, num, (i12 & 8) != 0 ? null : num2);
    }
}
