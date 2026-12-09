-- =========================================
-- 8.1 学習用初期データ
-- =========================================

INSERT INTO training_status (id,message)
    VALUES (1,'オンラインカフェのDB初期化が完了しました');

-- =========================================
-- 8.2 学習用ユーザー
-- =========================================

INSERT INTO app_users (
    username,
    email,
    password_hash,
    role,
    enabled
)
VALUES (
    'testcustomer',
    'customer@example.invalid',
    'NOT_A_VALID_PASSWORD_HASH',
    'CUSTOMER',
    false
)
ON CONFLICT (username) DO NOTHING;


INSERT INTO app_users (
    username,
    email,
    password_hash,
    role,
    enabled
)
VALUES (
    'testadmin',
    'admin@example.invalid',
    'NOT_A_VALID_PASSWORD_HASH',
    'ADMIN',
    false
)
ON CONFLICT (username) DO NOTHING;

-- =========================================
-- 8.5 初期商品データ
-- =========================================
INSERT INTO products (
    name,
    description,
    price,
    category,
    active
)
VALUES
(
    'ブレンドコーヒー',
    '香り豊かな定番のブレンドコーヒーです。',
    350.00,
    'DRINK',
    true
),
(
    'カフェラテ',
    'エスプレッソとミルクを組み合わせたカフェラテです。',
    400.00,
    'DRINK',
    true
),
(
    '紅茶',
    'すっきりとした味わいの紅茶です。',
    300.00,
    'DRINK',
    true
),
(
    'チーズケーキ',
    '濃厚でなめらかなチーズケーキです。',
    450.00,
    'FOOD',
    true
),
(
    'チョコレートマフィン',
    'チョコレートの風味を楽しめるマフィンです。',
    380.00,
    'FOOD',
    true
)
ON CONFLICT (name) DO NOTHING;

-- =========================================
-- 8.10 初期商品5件の画像パス
-- =========================================

UPDATE products
SET image_path =
    CASE name

        WHEN 'ブレンドコーヒー'
            THEN '/images/products/blend-coffee.jpeg'

        WHEN 'カフェラテ'
            THEN '/images/products/cafe-latte.jpeg'

        WHEN '紅茶'
            THEN '/images/products/tea.jpeg'

        WHEN 'チーズケーキ'
            THEN '/images/products/cheesecake.jpeg'

        WHEN 'チョコレートマフィン'
            THEN '/images/products/chocolate-muffin.jpeg'

        ELSE image_path

    END
WHERE name IN (
    'ブレンドコーヒー',
    'カフェラテ',
    '紅茶',
    'チーズケーキ',
    'チョコレートマフィン'
)
AND image_path IS NULL;